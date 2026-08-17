package com.example.f1_yonetim.service;

import com.example.f1_yonetim.dto.OfferRequest;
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
    private final ContractService contractService;

    public TeamPrincipalService(TeamRepository teamRepository,
                                DriverRepository driverRepository,
                                CarPartService carPartService,
                                ContractService contractService) {
        this.teamRepository = teamRepository;
        this.driverRepository = driverRepository;
        this.carPartService = carPartService;
        this.contractService = contractService;
    }

    public Team getPrincipalDashboard(Long teamId) {
        return teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));
    }

    @Transactional
    public String fireDriver(Long teamId, String driverId) {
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

        team.setBudget(team.getBudget() - severancePay);
        team.getDrivers().remove(driver);
        driver.setTeam(null);

        teamRepository.save(team);
        driverRepository.save(driver);

        return "PATRON KARARI (" + team.getTeamPrincipal() + "): " + driver.getName() +
                " ile sözleşme tek taraflı feshedildi! $" + String.format("%,.0f", severancePay) +
                " fesih tazminatı ödendi. Güncel Takım Bütçesi: $" + String.format("%,.0f", team.getBudget());
    }

    public CarPart upgradePart(Long teamId, PartType partType) {
        return carPartService.upgradePart(teamId, partType);
    }

    public String makeOffer(Long teamId, OfferRequest offer) {
        offer.setTeamId(teamId);
        return contractService.makeOfferToDriver(offer);
    }
}