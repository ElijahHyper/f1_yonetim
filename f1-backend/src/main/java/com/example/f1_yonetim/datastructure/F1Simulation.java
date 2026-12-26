package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;

// Veri yapilarini Spring olmadan denemek icin giris noktasi
public class F1Simulation {

    public static void main(String[] args) {
        runListScenario();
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
