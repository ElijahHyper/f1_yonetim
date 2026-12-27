package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;

// Dört veri yapısını birlikte kullanma
public class F1System {

    private final Team[] teams;                // sistemdeki takımlar
    private final DriverList drivers;          // tüm pilotlar
    private final TransferQueue transferQueue; // bekleyen transfer istekleri
    private final ReleaseStack releaseStack;   // ayrılma kayıtlari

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

    // Pilotu takımdan ayırma ve yığına koyma
    public String releaseDriver(String driverId, long releaseTime) {
        Driver driver = drivers.findDriver(driverId);
        if (driver == null) {
            return "Pilot bulunamadi: " + driverId;
        }
        if (driver.getTeam() == null) {
            return driver.getName() + " zaten takimsiz!";
        }

        Team eskiTakim = driver.getTeam();
        eskiTakim.getDrivers().remove(driver); // takımın listesinden çıkarma
        driver.setTeam(null);                  // pilotun üzerindeki takımı silme
        releaseStack.push(new ReleaseRecord(driver.getId(), eskiTakim.getName(), releaseTime));
        return driver.getName() + " " + eskiTakim.getName() + " takimindan ayrildi.";
    }

    // Kuyruktan bir isteği alır ve kuralları uygular veya reddeder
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

        // eski takımı varsa onun listesinden çıkarır
        if (driver.getTeam() != null) {
            driver.getTeam().getDrivers().remove(driver);
        }
        // yeni takıma bağlar
        driver.setTeam(yeniTakim);
        yeniTakim.getDrivers().add(driver);
        driver.setContractYears(1);

        return "KABUL: " + driver.getName() + " -> " + yeniTakim.getName() + " (1 yillik sozlesme)";
    }

    // Son ayrılmaya bakıp uygunsa geri alir, değilse kayıt stack'de kalır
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

        // uygunsa çıkarır ve geri alır
        releaseStack.pop();
        driver.setTeam(eskiTakim);
        eskiTakim.getDrivers().add(driver);
        return "GERI ALINDI: " + driver.getName() + " " + eskiTakim.getName() + " takimina dondu.";
    }

    // İsme gore takım arar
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
