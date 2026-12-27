package com.example.f1_yonetim.service;

import com.example.f1_yonetim.datastructure.ReleaseRecord;
import com.example.f1_yonetim.datastructure.ReleaseStack;
import com.example.f1_yonetim.datastructure.TransferQueue;
import com.example.f1_yonetim.datastructure.TransferRequest;
import com.example.f1_yonetim.dto.OfferRequest;
import com.example.f1_yonetim.model.Team;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// Transfer tekliflerini (kuyruk) ve kovma kayitlarini (yigin) yoneten ofis
// Not: sinif @Transactional DEGIL; kuyruk ve yigin bellekte durur
@Service
public class TransferOfficeService {

    private final ContractService contractService;
    private final TeamPrincipalService teamPrincipalService;
    private final TransferQueue transferQueue = new TransferQueue();
    private final ReleaseStack releaseStack = new ReleaseStack();

    public TransferOfficeService(ContractService contractService,
                                 TeamPrincipalService teamPrincipalService) {
        this.contractService = contractService;
        this.teamPrincipalService = teamPrincipalService;
    }

    // Teklifi kontrol eder, uygunsa kuyrugun sonuna ekler
    public synchronized String submitOffer(OfferRequest offer) {
        // gecersizse burada hata firlar, kuyruga girmez
        Team takim = contractService.validateOffer(offer);

        TransferRequest request = new TransferRequest(
                offer.getDriverId().toUpperCase(),
                takim.getName(),
                System.currentTimeMillis(),
                offer);
        transferQueue.enqueue(request);

        return "TEKLİF SIRAYA ALINDI! " + request.getDriverId() + " için sıra numaranız: " + transferQueue.size();
    }

    // Siradaki teklifi isler; kabul de ret de olsa istek kuyruktan cikar
    public synchronized String processNextOffer() {
        TransferRequest request = transferQueue.peek(); // siradakine bak
        if (request == null) {
            return "Kuyrukta islenecek teklif yok!";
        }

        try {
            String sonuc = contractService.makeOfferToDriver(request.getOffer());
            transferQueue.dequeue(); // islendi, simdi cikar
            return sonuc;
        } catch (ResponseStatusException e) {
            transferQueue.dequeue(); // reddedildi, yine de cikar
            return "REDDEDİLDİ: " + e.getReason();
        }
    }

    // Bekleyen teklifleri sirayla dizi olarak dondurur
    public synchronized TransferRequest[] getPendingOffers() {
        return transferQueue.toArray();
    }

    // Pilotu kovar ve kaydi geri alma yiginina koyar
    public synchronized String fireDriver(Long teamId, String driverId) {
        ReleaseRecord record = teamPrincipalService.fireDriver(teamId, driverId);
        releaseStack.push(record);

        return "PATRON KARARI: " + record.getDriverId() + " pilotu " + record.getTeamName() +
                " takımından kovuldu! $" + String.format("%,.0f", record.getSeverancePay()) +
                " fesih tazminatı ödendi.";
    }

    // Son kovmayi geri alir (LIFO)
    public synchronized String undoLastRelease() {
        ReleaseRecord record = releaseStack.peek(); // once sadece bak
        if (record == null) {
            return "Geri alınacak kovma kaydı yok!";
        }

        try {
            String sonuc = teamPrincipalService.undoRelease(record);
            releaseStack.pop(); // geri alindi, kaydi yigindan cikar
            return "GERİ ALINDI! " + sonuc;
        } catch (ResponseStatusException e) {
            // Koltuk doluysa kayit yiginda kalir, diger engellerde yigindan cikar
            if (e.getStatusCode().value() != HttpStatus.BAD_REQUEST.value()) {
                releaseStack.pop();
            }
            return "GERİ ALINAMADI: " + e.getReason();
        }
    }

    // Kovma kayitlarini tepeden asagi dizi olarak dondurur
    public synchronized ReleaseRecord[] getReleaseRecords() {
        return releaseStack.toArray();
    }
}
