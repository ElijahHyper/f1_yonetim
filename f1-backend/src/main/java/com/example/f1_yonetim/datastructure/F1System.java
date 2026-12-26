package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;

// Dort veri yapisini birlikte kullanan F1 yonetim cekirdegi
public class F1System {

    private final Team[] teams;                // sistemdeki takimlar
    private final DriverList drivers;          // tum pilotlar (bagli liste)
    private final TransferQueue transferQueue; // bekleyen transfer istekleri (kuyruk)
    private final ReleaseStack releaseStack;   // ayrilma kayitlari (yigin)

    public F1System(Team... teams) {
        this.teams = teams;
        this.drivers = new DriverList();
        this.transferQueue = new TransferQueue();
        this.releaseStack = new ReleaseStack();
    }

    public boolean addDriver(Driver driver) {
        return drivers.addDriver(driver);
    }

    public void addTransferRequest(TransferRequest request) {
        transferQueue.enqueue(request);
    }

    public void addReleaseRecord(ReleaseRecord record) {
        releaseStack.push(record);
    }

    // Pilotu takimindan ayirir ve kaydi yigina koyar
    public String releaseDriver(String driverId, long releaseTime) {
        Driver driver = drivers.findDriver(driverId);
        if (driver == null) {
            return "Pilot bulunamadi: " + driverId;
        }
        if (driver.getTeam() == null) {
            return driver.getName() + " zaten takimsiz!";
        }

        Team eskiTakim = driver.getTeam();
        eskiTakim.getDrivers().remove(driver); // takimin listesinden cikar
        driver.setTeam(null);                  // pilotun uzerindeki takimi sil
        releaseStack.push(new ReleaseRecord(driver.getId(), eskiTakim.getName(), releaseTime));
        return driver.getName() + " " + eskiTakim.getName() + " takimindan ayrildi.";
    }

    // Kuyruktan bir istegi alir, kurallara gore uygular veya reddeder
    public String processTransferRequest() {
        TransferRequest request = transferQueue.dequeue();
        if (request == null) {
            return "Kuyruk bos! Islenecek istek yok.";
        }

        Driver driver = drivers.findDriver(request.getDriverId());
        if (driver == null) {
            return "REDDEDILDI: Pilot bulunamadi (" + request.getDriverId() + ")";
        }

        Team yeniTakim = findTeam(request.getTeamName());
        if (yeniTakim == null) {
            return "REDDEDILDI: Takim bulunamadi (" + request.getTeamName() + ")";
        }

        if (driver.getTeam() == yeniTakim) {
            return "REDDEDILDI: " + driver.getName() + " zaten " + yeniTakim.getName() + " takiminda!";
        }

        if (yeniTakim.getDrivers().size() >= 2) {
            return "REDDEDILDI: " + yeniTakim.getName() + " takiminda bos koltuk yok!";
        }

        // eski takimi varsa onun listesinden cikar
        if (driver.getTeam() != null) {
            driver.getTeam().getDrivers().remove(driver);
        }
        // yeni takima bagla (iki yon birlikte)
        driver.setTeam(yeniTakim);
        yeniTakim.getDrivers().add(driver);
        driver.setContractYears(1);

        return "KABUL: " + driver.getName() + " -> " + yeniTakim.getName() + " (1 yillik sozlesme)";
    }

    // Son ayrilmaya bakip uygunsa geri alir, degilse kayit yiginda kalir
    public String undoLastRelease() {
        ReleaseRecord record = releaseStack.peek(); // once sadece bak
        if (record == null) {
            return "Geri alinacak ayrilik kaydi yok!";
        }

        Driver driver = drivers.findDriver(record.getDriverId());
        if (driver == null) {
            return "Geri alinamadi: Pilot sistemde yok, kayit yiginda kaldi.";
        }

        Team eskiTakim = findTeam(record.getTeamName());
        if (eskiTakim == null) {
            return "Geri alinamadi: Takim bulunamadi, kayit yiginda kaldi.";
        }

        if (driver.getTeam() != null) {
            return "Geri alinamadi: " + driver.getName() + " su an baska takimda, kayit yiginda kaldi.";
        }

        if (eskiTakim.getDrivers().size() >= 2) {
            return "Geri alinamadi: " + eskiTakim.getName() + " takiminda bos koltuk yok, kayit yiginda kaldi.";
        }

        // uygunsa simdi cikar ve geri al
        releaseStack.pop();
        driver.setTeam(eskiTakim);
        eskiTakim.getDrivers().add(driver);
        return "GERI ALINDI: " + driver.getName() + " " + eskiTakim.getName() + " takimina dondu.";
    }

    // Isme gore takim arar (buyuk/kucuk harf fark etmez)
    private Team findTeam(String teamName) {
        if (teamName == null) {
            return null;
        }
        for (Team t : teams) {
            if (t != null && t.getName() != null && t.getName().equalsIgnoreCase(teamName)) {
                return t;
            }
        }
        return null;
    }

    public void printDrivers() {
        drivers.printList();
    }

    public void printTransferQueue() {
        transferQueue.printQueue();
    }

    public void printReleaseStack() {
        releaseStack.printStack();
    }

    public void printDriversByRating() {
        DriverSorter.sortByRating(drivers).printList();
    }

    public void printSystemState() {
        System.out.println("=== SISTEM DURUMU ===");
        System.out.println("- Pilotlar (" + drivers.size() + "):");
        drivers.printList();
        System.out.println("- Transfer Kuyrugu:");
        transferQueue.printQueue();
        System.out.println("- Ayrilma Yigini:");
        releaseStack.printStack();
    }
}
