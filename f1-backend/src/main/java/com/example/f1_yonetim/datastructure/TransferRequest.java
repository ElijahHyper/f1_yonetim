package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.dto.OfferRequest;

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
    private final OfferRequest offer; // teklifin tam detayi (istege bagli, null olabilir)

    // Eski kullanim: teklif detayi olmadan
    public TransferRequest(String driverId, String teamName, long requestTime) {
        this(driverId, teamName, requestTime, null);
    }

    public TransferRequest(String driverId, String teamName, long requestTime, OfferRequest offer) {
        this.driverId = driverId;
        this.teamName = teamName;
        this.requestTime = requestTime;
        this.offer = offer;
    }

    public String getDriverId() { return driverId; }
    public String getTeamName() { return teamName; }
    public long getRequestTime() { return requestTime; }
    public OfferRequest getOffer() { return offer; }

    // "[saat] VET -> Ferrari" bicimi
    @Override
    public String toString() {
        String saat = FMT.format(Instant.ofEpochMilli(requestTime));
        return "[" + saat + "] " + driverId + " -> " + teamName;
    }
}
