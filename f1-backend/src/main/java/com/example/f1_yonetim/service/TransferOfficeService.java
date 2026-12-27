package com.example.f1_yonetim.service;

import com.example.f1_yonetim.datastructure.TransferQueue;
import com.example.f1_yonetim.datastructure.TransferRequest;
import com.example.f1_yonetim.dto.OfferRequest;
import com.example.f1_yonetim.model.Team;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// Transfer tekliflerini kuyrukta tutan ve sirayla isleyen ofis
// Not: sinif @Transactional DEGIL; su anlik kuyruk bellekte durur
@Service
public class TransferOfficeService {

    private final ContractService contractService;
    private final TransferQueue transferQueue = new TransferQueue();

    public TransferOfficeService(ContractService contractService) {
        this.contractService = contractService;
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
}
