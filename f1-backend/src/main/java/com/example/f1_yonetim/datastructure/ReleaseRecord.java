package com.example.f1_yonetim.datastructure;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

// Takimdan ayrilma (kovulma/sozlesme bitimi) kaydi
public class ReleaseRecord {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("HH:mm:ss").withZone(ZoneId.systemDefault());

    private final String driverId;  // pilot kodu
    private final String teamName;  // ayrildigi takim
    private final long releaseTime; // ayrilma zamani (milisaniye)

    public ReleaseRecord(String driverId, String teamName, long releaseTime) {
        this.driverId = driverId;
        this.teamName = teamName;
        this.releaseTime = releaseTime;
    }

    public String getDriverId() { return driverId; }
    public String getTeamName() { return teamName; }
    public long getReleaseTime() { return releaseTime; }

    // "[saat] STR ayrildi: Aston Martin" bicimi
    @Override
    public String toString() {
        String saat = FMT.format(Instant.ofEpochMilli(releaseTime));
        return "[" + saat + "] " + driverId + " ayrildi: " + teamName;
    }
}
