package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

// Takımdan ayrılma
public class ReleaseRecord {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("HH:mm:ss").withZone(ZoneId.systemDefault());

    private final String driverId;   // pilotun kodu
    private final String teamName;   // ayrıldığı takım
    private final long releaseTime;  // ayrılma zamanı

    // Geri alma icin gerekli ek bilgiler
    private final Long teamId;           // takımın idsi
    private final double salary;         // kovulmadan önceki maaş
    private final Integer contractYears; // kovulmadan önceki sözleşme yılı
    private final double severancePay;   // ödenen fesih tazminatı

    public ReleaseRecord(String driverId, String teamName, long releaseTime) {
        this(driverId, teamName, releaseTime, null, 0.0, 0, 0.0);
    }

    // Pilot ve takımdan bilgileri otomatik alan constructor
    public ReleaseRecord(Driver driver, Team team, double severancePay, long releaseTime) {
        this(driver.getId(), team.getName(), releaseTime,
                team.getId(), driver.getSalary(), driver.getContractYears(), severancePay);
    }

    private ReleaseRecord(String driverId, String teamName, long releaseTime,
                          Long teamId, double salary, Integer contractYears, double severancePay) {
        this.driverId = driverId;
        this.teamName = teamName;
        this.releaseTime = releaseTime;
        this.teamId = teamId;
        this.salary = salary;
        this.contractYears = contractYears;
        this.severancePay = severancePay;
    }

    public String getDriverId() { return driverId; }
    public String getTeamName() { return teamName; }
    public long getReleaseTime() { return releaseTime; }
    public Long getTeamId() { return teamId; }
    public double getSalary() { return salary; }
    public Integer getContractYears() { return contractYears; }
    public double getSeverancePay() { return severancePay; }

    @Override
    public String toString() {
        String saat = FMT.format(Instant.ofEpochMilli(releaseTime));
        return "[" + saat + "] " + driverId + " ayrildi: " + teamName;
    }
}
