package com.example.f1_yonetim.datastructure;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

// Transfer pazarina gelen tek bir teklif
public class TransferRequest {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("HH:mm:ss").withZone(ZoneId.systemDefault());

    private final String driverId;    // istenen pilot kodu
    private final String teamName;    // teklif veren takim
    private final long requestTime;   // istek zamani (milisaniye)

    public TransferRequest(String driverId, String teamName, long requestTime) {
        this.driverId = driverId;
        this.teamName = teamName;
        this.requestTime = requestTime;
    }

    public String getDriverId() { return driverId; }
    public String getTeamName() { return teamName; }
    public long getRequestTime() { return requestTime; }

    // "[saat] VET -> Ferrari" bicimi
    @Override
    public String toString() {
        String saat = FMT.format(Instant.ofEpochMilli(requestTime));
        return "[" + saat + "] " + driverId + " -> " + teamName;
    }
}
