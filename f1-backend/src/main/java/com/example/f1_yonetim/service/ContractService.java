package com.example.f1_yonetim.service;

import com.example.f1_yonetim.dto.OfferRequest;
import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.DriverRepository;
import com.example.f1_yonetim.repository.TeamRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ContractService {

    private final DriverRepository driverRepository;
    private final TeamRepository teamRepository;

    public ContractService(DriverRepository driverRepository, TeamRepository teamRepository) {
        this.driverRepository = driverRepository;
        this.teamRepository = teamRepository;
    }

    // Teklifi hicbir veriyi degistirmeden kontrol eder, teklifi veren takimi dondurur
    @Transactional(readOnly = true)
    public Team validateOffer(OfferRequest offer) {
        Team buyerTeam = teamRepository.findById(offer.getTeamId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        Driver driver = driverRepository.findById(offer.getDriverId().toUpperCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pilot bulunamadı!"));

        checkOffer(buyerTeam, driver, offer); // kural ihlali varsa burada hata firlar
        return buyerTeam;
    }

    @Transactional
    public String makeOfferToDriver(OfferRequest offer) {
        Team buyerTeam = teamRepository.findById(offer.getTeamId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        Driver driver = driverRepository.findById(offer.getDriverId().toUpperCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pilot bulunamadı!"));

        // 1-6. kontroller ve tazminat hesabi burada yapilir
        double buyoutFee = checkOffer(buyerTeam, driver, offer);

        Team formerTeam = driver.getTeam();
        int years = (offer.getContractYears() != null) ? offer.getContractYears() : 1;
        double totalCost = offer.getOfferedSalary() + buyoutFee;

        // 7. Bütçe Transferleri
        buyerTeam.setBudget(buyerTeam.getBudget() - totalCost);
        teamRepository.save(buyerTeam);

        // Eski takıma tazminat ödemesi yapılıyor ($215M tavanı gözetilerek)
        if (formerTeam != null) {
            double updatedFormerBudget = Math.min(215000000.0, formerTeam.getBudget() + buyoutFee);
            formerTeam.setBudget(updatedFormerBudget);
            teamRepository.save(formerTeam);
        }

        // 8. Sözleşme İmzalanıyor ve Transfer Tamamlanıyor
        // Pilotu eski takimin listesinden cikar, yeni takimin listesine ekle
        if (formerTeam != null) {
            formerTeam.getDrivers().remove(driver);
        }
        driver.setTeam(buyerTeam);
        buyerTeam.getDrivers().add(driver);
        driver.setSalary(offer.getOfferedSalary());
        driver.setContractYears(years);
        driverRepository.save(driver);

        String successMsg = "ANLAŞMA SAĞLANDI! 🏎️ " + driver.getName() + ", " + buyerTeam.getName() +
                " ile " + years + " yıllık sözleşme imzaladı!";
        if (buyoutFee > 0) {
            successMsg += " (" + formerTeam.getName() + " takımına $" + String.format("%,.0f", buyoutFee) + " tazminat ödendi.)";
        }
        return successMsg;
    }

    // 1-6. kontroller; hicbir veriyi degistirmez, eski takima odenecek tazminati dondurur
    private double checkOffer(Team buyerTeam, Driver driver, OfferRequest offer) {
        // 1. Kendi takımında mı kontrolü
        if (driver.getTeam() != null && driver.getTeam().getId().equals(buyerTeam.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bu pilot zaten sizin takımınızda!");
        }

        // 2. Sürücü Kotası Kontrolü (Max 2 Pilot)
        if (buyerTeam.getDrivers().size() >= 2) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Takımınızda zaten 2 ana pilot var! Önce birini kovmalısınız.");
        }

        // 3. Maksimum Sözleşme Süresi Kontrolü (1 - 6 Yıl)
        int years = (offer.getContractYears() != null) ? offer.getContractYears() : 1;
        if (years < 1 || years > 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sözleşme süresi en az 1, en fazla 6 yıl olabilir!");
        }

        // 4. Maaş Beklentisi Kontrolü
        if (offer.getOfferedSalary() < driver.getExpectedSalary()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "TEKLİF REDDEDİLDİ! " + driver.getName() + " yıllık en az $" +
                            String.format("%,.0f", driver.getExpectedSalary()) + " maaş istiyor. Sizin teklifiniz: $" +
                            String.format("%,.0f", offer.getOfferedSalary())
            );
        }

        // 5. 💸 Tazminat (Buyout) Hesaplaması (Sözleşmeli ise 1/4 Bonservis Ödenir)
        double buyoutFee = 0.0;
        Team formerTeam = driver.getTeam();

        if (formerTeam != null) {
            double remainingTotalContractValue = driver.getSalary() * driver.getContractYears();
            buyoutFee = remainingTotalContractValue / 4.0; // Sözleşmenin 4'te 1'i tazminat
        }

        double totalCost = offer.getOfferedSalary() + buyoutFee;

        // 6. Takım Bütçe Kontrolü
        if (buyerTeam.getBudget() < totalCost) {
            if (buyoutFee > 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "BÜTÇE YETERSİZ! Pilotun Maaşı ($" + String.format("%,.0f", offer.getOfferedSalary()) +
                                ") + Eski Takımına Bonservis Tazminatı ($" + String.format("%,.0f", buyoutFee) +
                                ") Toplam: $" + String.format("%,.0f", totalCost) + " gereklidir. Kalan Bütçeniz: $" +
                                String.format("%,.0f", buyerTeam.getBudget()));
            } else {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bütçeniz bu pilotun maaşını karşılamaya yetmiyor!");
            }
        }

        return buyoutFee;
    }
}
