package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.datastructure.DriverList;
import com.example.f1_yonetim.datastructure.DriverSorter;
import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.DriverRepository;
import com.example.f1_yonetim.repository.TeamRepository;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverRepository driverRepository;
    private final TeamRepository teamRepository;

    public DriverController(DriverRepository driverRepository, TeamRepository teamRepository) {
        this.driverRepository = driverRepository;
        this.teamRepository = teamRepository;
    }

    // 📋 Tüm Pilot Havuzunu Getir (Transfer Pazarı için, ratinge gore sirali)
    @GetMapping
    public Driver[] getAllDrivers() {
        // Veritabanindan gelenleri kendi listemize al, Merge Sort ile sirala, dizi olarak don
        DriverList liste = DriverList.of(driverRepository.findAll());
        DriverList sirali = DriverSorter.sortByRating(liste);
        return sirali.toArray();
    }

    // ➕ Yeni Sürücü Ekle
    @PostMapping
    public Driver createDriver(@RequestBody Driver driver) {
        if (driver.getId() != null) {
            driver.setId(driver.getId().toUpperCase());
        }
        return driverRepository.save(driver);
    }

    // 🗑️ Pilotu Tamamen Sistemden / Veritabanından Sil
    @Transactional
    @DeleteMapping("/{id}")
    public String deleteDriver(@PathVariable String id) {
        String driverId = id.toUpperCase();

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Hata: " + driverId + " kodlu pilot bulunamadı!"
                ));

        Team team = driver.getTeam();
        if (team != null) {
            team.getDrivers().remove(driver);
            driver.setTeam(null);
        }

        driverRepository.delete(driver);

        return driverId + " kodlu pilot sistemden tamamen silindi.";
    }

    // ✍️ Manuel / Doğrudan Takıma Pilot Atama (Admin / Test için)
    @Transactional
    @PutMapping("/{driverId}/assign-team/{teamId}")
    public Driver assignTeamToDriver(@PathVariable String driverId, @PathVariable Long teamId) {
        String code = driverId.toUpperCase();

        Driver driver = driverRepository.findById(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, code + " ID'li pilot bulunamadı!"));

        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, teamId + " ID'li takım bulunamadı!"));

        if (driver.getTeam() != null) {
            driver.getTeam().getDrivers().remove(driver);
        }

        driver.setTeam(team);
        team.getDrivers().add(driver);

        return driverRepository.save(driver);
    }

    // 🔓 Pilotu Takımdan Serbest Bırak (Free Agent Yap)
    @Transactional
    @PutMapping("/{driverId}/release")
    public Driver releaseDriverFromTeam(@PathVariable String driverId) {
        String code = driverId.toUpperCase();

        Driver driver = driverRepository.findById(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pilot bulunamadı: " + code));

        if (driver.getTeam() != null) {
            driver.getTeam().getDrivers().remove(driver);
            driver.setTeam(null);
        }

        // 🌟 Serbest oyuncu statüsüne getirildiği için maaşı ve sözleşme yılı sıfırlanır
        driver.setSalary(0.0);
        driver.setContractYears(0);

        return driverRepository.save(driver);
    }
}