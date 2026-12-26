package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;

// Veri yapilarini Spring olmadan denemek icin giris noktasi
public class F1Simulation {

    public static void main(String[] args) {
        runListScenario();
        System.out.println();
        runQueueScenario();
    }

    static void runListScenario() {
        DriverList liste = new DriverList();

        liste.addDriver(pilot("VER", "Max Verstappen", 96, "Red Bull Racing", 4));
        liste.addDriver(pilot("HAM", "Lewis Hamilton", 92, "Ferrari", 2));
        liste.addDriver(pilot("NOR", "Lando Norris", 91, "McLaren", 3));
        liste.addDriver(pilot("LEC", "Charles Leclerc", 90, "Ferrari", 3));
        liste.addDriver(pilot("ALO", "Fernando Alonso", 89, "Aston Martin", 2));

        System.out.println("--- Baslangic Listesi (" + liste.size() + " pilot) ---");
        liste.printList();

        // kucuk harfle de silebiliyoruz
        Driver silinen = liste.removeDriver("nor");
        System.out.println("\nSilinen pilot: " + (silinen != null ? silinen.getName() : "yok"));

        Driver bulunan = liste.findDriver("LEC");
        System.out.println("Aranan pilot (LEC): " + (bulunan != null ? bulunan.getName() : "bulunamadi"));

        System.out.println("\n--- Son Liste (" + liste.size() + " pilot) ---");
        liste.printList();
    }

    static void runQueueScenario() {
        TransferQueue kuyruk = new TransferQueue();
        long simdi = System.currentTimeMillis();

        // 8 istek, aralari birer saniye
        kuyruk.enqueue(new TransferRequest("VET", "Ferrari", simdi));
        kuyruk.enqueue(new TransferRequest("TSU", "Red Bull Racing", simdi + 1000));
        kuyruk.enqueue(new TransferRequest("RIC", "Audi", simdi + 2000));
        kuyruk.enqueue(new TransferRequest("VET", "Williams", simdi + 3000));
        kuyruk.enqueue(new TransferRequest("ROS", "Mercedes", simdi + 4000));
        kuyruk.enqueue(new TransferRequest("BUT", "McLaren", simdi + 5000));
        kuyruk.enqueue(new TransferRequest("MAS", "Ferrari", simdi + 6000));
        kuyruk.enqueue(new TransferRequest("WEB", "Red Bull Racing", simdi + 7000));

        System.out.println("--- Transfer Kuyrugu (" + kuyruk.size() + " istek) ---");
        kuyruk.printQueue();

        // ilk 3 istegi isle (FIFO)
        System.out.println("\n--- Islenen 3 Istek ---");
        for (int i = 0; i < 3; i++) {
            TransferRequest istek = kuyruk.dequeue();
            System.out.println("Islendi: " + istek);
        }

        System.out.println("\n--- Kalan Kuyruk (" + kuyruk.size() + " istek) ---");
        kuyruk.printQueue();
    }

    // Kucuk yardimci: takimi ve sozlesmesi olan test pilotu olusturur
    private static Driver pilot(String id, String name, int rating, String takimAdi, int yil) {
        Team takim = new Team();
        takim.setName(takimAdi);

        Driver d = new Driver(id, name, rating, 0.0);
        d.setTeam(takim);
        d.setContractYears(yil);
        return d;
    }
}
