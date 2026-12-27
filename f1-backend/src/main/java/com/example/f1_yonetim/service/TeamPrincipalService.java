package com.example.f1_yonetim.service;

import com.example.f1_yonetim.datastructure.ReleaseRecord;
import com.example.f1_yonetim.model.CarPart;
import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.PartType;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.DriverRepository;
import com.example.f1_yonetim.repository.TeamRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TeamPrincipalService {

    private final TeamRepository teamRepository;
    private final DriverRepository driverRepository;
    private final CarPartService carPartService;

    public TeamPrincipalService(TeamRepository teamRepository,
                                DriverRepository driverRepository,
                                CarPartService carPartService) {
        this.teamRepository = teamRepository;
        this.driverRepository = driverRepository;
        this.carPartService = carPartService;
    }

    public Team getPrincipalDashboard(Long teamId) {
        return teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));
    }

    // Pilotu kovar, geri alinabilmesi icin ReleaseRecord dondurur
    @Transactional
    public ReleaseRecord fireDriver(Long teamId, String driverId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        Driver driver = driverRepository.findById(driverId.toUpperCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pilot bulunamadı!"));

        if (driver.getTeam() == null || !driver.getTeam().getId().equals(teamId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bu pilot senin takımında yarışmıyor!");
        }

        double severancePay = driver.getSalary() * 0.5;

        if (team.getBudget() < severancePay) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "BÜTÇE YETERSİZ! " + driver.getName() + " isimli pilotu kovmak için $" +
                            String.format("%,.0f", severancePay) + " fesih tazminatı gerekiyor. Bütçeniz: $" +
                            String.format("%,.0f", team.getBudget())
            );
        }

        // Kaydi pilotun takimi silinmeden once olustur (maas ve sozlesme hala uzerinde)
        ReleaseRecord record = new ReleaseRecord(driver, team, severancePay, System.currentTimeMillis());

        team.setBudget(team.getBudget() - severancePay);
        team.getDrivers().remove(driver);
        driver.setTeam(null);

        teamRepository.save(team);
        driverRepository.save(driver);

        return record;
    }

    // Son kovmayi geri alir: pilotu eski maasi ve sozlesmesiyle takimina dondurur, tazminati iade eder
    @Transactional
    public String undoRelease(ReleaseRecord record) {
        Driver driver = driverRepository.findById(record.getDriverId().toUpperCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Pilot bulunamadı! (" + record.getDriverId() + ")"));

        Team team;
        if (record.getTeamId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!");
        }
        team = teamRepository.findById(record.getTeamId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        if (driver.getTeam() != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    driver.getName() + " şu an başka bir takımda oynuyor!");
        }

        if (team.getDrivers().size() >= 2) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    team.getName() + " takımında boş koltuk yok!");
        }

        // Tazminati iade et, 215M tavanini asma
        double yeniButce = Math.min(215000000.0, team.getBudget() + record.getSeverancePay());
        team.setBudget(yeniButce);

        // Pilotu eski maasi ve sozlesmesiyle takima geri koy (iki yon birlikte)
        driver.setTeam(team);
        team.getDrivers().add(driver);
        driver.setSalary(record.getSalary());
        driver.setContractYears(record.getContractYears());

        teamRepository.save(team);
        driverRepository.save(driver);

        return driver.getName() + " " + team.getName() + " takımına geri döndü! $" +
                String.format("%,.0f", record.getSeverancePay()) + " tazminat iade edildi.";
    }

    public CarPart upgradePart(Long teamId, PartType partType) {
        return carPartService.upgradePart(teamId, partType);
    }
}
