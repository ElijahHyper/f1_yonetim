package com.example.f1_yonetim.service;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.DriverRepository;
import com.example.f1_yonetim.repository.TeamRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminService {

    private final TeamRepository teamRepository;
    private final DriverRepository driverRepository;

    public AdminService(TeamRepository teamRepository, DriverRepository driverRepository) {
        this.teamRepository = teamRepository;
        this.driverRepository = driverRepository;
    }

    // 🔒 ŞİFRE PARAMETRESİ VE KAYDI EKLENDİ (YENİ PATRON ATAMA İÇİN)
    @Transactional
    public Team assignPrincipal(Long teamId, String principalName, String password) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));
        team.setTeamPrincipal(principalName);
        team.setPrincipalPassword(password);
        return teamRepository.save(team);
    }

    // 🔑 MEVCUT PATRONA SADECE ŞİFRE ATA / SIFIRLA
    @Transactional
    public Team setPrincipalPassword(Long teamId, String newPassword) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        team.setPrincipalPassword(newPassword);
        return teamRepository.save(team);
    }

    @Transactional
    public Team fineTeam(Long teamId, Double penaltyAmount, String reason) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        if (team.getBudget() < penaltyAmount) {
            team.setBudget(0.0);
        } else {
            team.setBudget(team.getBudget() - penaltyAmount);
        }
        return teamRepository.save(team);
    }

    // 💰 TAKIMA BÜTÇE EKLE / VER (FIA Desteği/Teşvik)
    @Transactional
    public Team addBudgetToTeam(Long teamId, Double amount, String reason) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        double newBudget = team.getBudget() + amount;
        // Budget Cap üst sınırı $215M
        if (newBudget > 215000000.0) {
            team.setBudget(215000000.0);
        } else {
            team.setBudget(newBudget);
        }
        return teamRepository.save(team);
    }

    @Transactional
    public String resetSeasonBudgets(Double budgetCap) {
        List<Team> teams = teamRepository.findAll();
        for (Team team : teams) {
            team.setBudget(budgetCap);
        }
        teamRepository.saveAll(teams);
        return "Tüm takımların yeni sezon bütçeleri $" + String.format("%,.0f", budgetCap) + " olarak güncellendi!";
    }

    @Transactional
    public String expelTeam(Long teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Takım bulunamadı!"));

        for (Driver driver : new ArrayList<>(team.getDrivers())) {
            driver.setTeam(null);
            driverRepository.save(driver);
        }
        team.getDrivers().clear();

        String teamName = team.getName();
        teamRepository.delete(team);

        return "FIA KARARI: " + teamName + " takımı F1 liginden ihraç edildi! Pilotları serbest statüye geçti.";
    }
}