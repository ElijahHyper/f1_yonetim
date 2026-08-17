package com.example.f1_yonetim.service;

import com.example.f1_yonetim.model.CarPart;
import com.example.f1_yonetim.model.PartType;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.CarPartRepository;
import com.example.f1_yonetim.repository.TeamRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class CarPartService {

    private final CarPartRepository carPartRepository;
    private final TeamRepository teamRepository;

    public CarPartService(CarPartRepository carPartRepository, TeamRepository teamRepository) {
        this.carPartRepository = carPartRepository;
        this.teamRepository = teamRepository;
    }

    @Transactional
    public CarPart upgradePart(Long teamId, PartType partType) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        CarPart part = carPartRepository.findByTeamIdAndPartType(teamId, partType)
                .orElseGet(() -> {
                    CarPart newPart = new CarPart(partType, team);
                    if (partType == PartType.POWER_UNIT) {
                        newPart.setSupplier(getDefaultSupplierForTeam(teamId));
                    }
                    return newPart;
                });

        double upgradeCost = calculateUpgradeCost(partType, part.getLevel());

        if (team.getBudget() < upgradeCost) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "BÜTÇE YETERSİZ! " + part.getVersionName() + " (Seviye " + part.getLevel() + " -> " + (part.getLevel() + 1) +
                            ") geliştirmesi için $" + String.format("%,.0f", upgradeCost) +
                            " gerekiyor. Takımın mevcut bütçesi: $" + String.format("%,.0f", team.getBudget())
            );
        }

        double rawGain = ThreadLocalRandom.current().nextDouble(1.0, 8.5);
        double performanceGain = Math.round(rawGain * 10.0) / 10.0;

        team.setBudget(team.getBudget() - upgradeCost);
        part.setLevel(part.getLevel() + 1);
        part.setPerformancePoints(part.getPerformancePoints() + performanceGain);

        teamRepository.save(team);
        return carPartRepository.save(part);
    }

    private double calculateUpgradeCost(PartType partType, int currentLevel) {
        double baseCost = switch (partType) {
            case POWER_UNIT         -> 10_000_000.0;
            case CHASSIS, UNDERFLOOR -> 8_000_000.0;
            case REAR_WING, FRONT_WING -> 5_000_000.0;
            case SUSPENSION, SIDEPODS  -> 3_000_000.0;
        };

        return baseCost * currentLevel;
    }

    private String getDefaultSupplierForTeam(Long teamId) {
        return switch (teamId.intValue()) {
            case 1, 8, 11  -> "Ferrari";
            case 2, 4, 6, 7 -> "Mercedes";
            case 3, 9      -> "Red Bull Ford";
            case 5         -> "Honda";
            case 10        -> "Audi";
            default        -> "Ferrari";
        };
    }
}