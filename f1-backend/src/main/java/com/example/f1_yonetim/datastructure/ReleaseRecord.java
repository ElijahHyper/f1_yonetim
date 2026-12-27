package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

// Takimdan ayrilma (kovulma/sozlesme bitimi) kaydi
public class ReleaseRecord {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("HH:mm:ss").withZone(ZoneId.systemDefault());

    private final String driverId;   // pilot kodu
    private final String teamName;   // ayrildigi takim
    private final long releaseTime;  // ayrilma zamani (milisaniye)

    // Geri alma icin gerekli ek bilgiler
    private final Long teamId;           // takimin veritabani id'si
    private final double salary;         // kovulmadan onceki maas
    private final Integer contractYears; // kovulmadan onceki sozlesme yili
    private final double severancePay;   // odenen fesih tazminati

    // Eski kullanim: ek bilgi olmadan
    public ReleaseRecord(String driverId, String teamName, long releaseTime) {
        this(driverId, teamName, releaseTime, null, 0.0, 0, 0.0);
    }

    // Pilot ve takimdan bilgileri otomatik alan constructor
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

    // "[saat] STR ayrildi: Aston Martin" bicimi
    @Override
    public String toString() {
        String saat = FMT.format(Instant.ofEpochMilli(releaseTime));
        return "[" + saat + "] " + driverId + " ayrildi: " + teamName;
    }
}
