package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;

// Pilotlari tutan liste
public class DriverList {

    private DriverNode head; // ilk düğüm
    private DriverNode tail; // son düğüm
    private int size;        // pilot sayısı

    // Sona ekler, aynı kodlu pilot varsa eklemez
    public boolean addDriver(Driver driver) {
        if (driver == null || driver.getId() == null) {
            throw new IllegalArgumentException("Pilot ve pilot kodu bos olamaz!");
        }
        if (findDriver(driver.getId()) != null) {
            return false;
        }
        append(driver);
        return true;
    }

    // Tekrar kontrolu yapmadan sona ekler
    void append(Driver driver) {
        DriverNode yeni = new DriverNode(driver);
        if (head == null) {       // liste bos
            head = yeni;
            tail = yeni;
        } else {
            tail.next = yeni;     // eski son düğüm yeniye baglanır
            tail = yeni;          // tail artık yeni düğüm olur
        }
        size++;
    }

    // Koda göre siler, silineni dondurur
    public Driver removeDriver(String id) {
        if (id == null) {
            return null;
        }
        DriverNode onceki = null;
        DriverNode simdiki = head;
        while (simdiki != null) {
            if (simdiki.driver.getId().equalsIgnoreCase(id)) {
                if (onceki == null) {          // baştaki eleman
                    head = simdiki.next;
                } else {                       // ortadaki veya sondaki eleman
                    onceki.next = simdiki.next;
                }
                if (simdiki == tail) {         // sondaysa tail geri çekilir
                    tail = onceki;
                }
                simdiki.next = null;
                size--;
                return simdiki.driver;
            }
            onceki = simdiki;
            simdiki = simdiki.next;
        }
        return null;
    }

    // Koda gore arar, bulamazsa null döndürür
    public Driver findDriver(String id) {
        if (id == null) {
            return null;
        }
        DriverNode simdiki = head;
        while (simdiki != null) {
            if (simdiki.driver.getId().equalsIgnoreCase(id)) {
                return simdiki.driver;
            }
            simdiki = simdiki.next;
        }
        return null;
    }

    public int size() {
        return size;
    }

    // İlk düğümü dondurur
    DriverNode getHead() {
        return head;
    }

    // Verilen pilotlardan yeni bir liste kurar
    public static DriverList of(Iterable<Driver> drivers) {
        DriverList liste = new DriverList();
        for (Driver d : drivers) {
            liste.append(d);
        }
        return liste;
    }

    // Listedeki pilotlari sırayla diziye aktarır
    public Driver[] toArray() {
        Driver[] dizi = new Driver[size];
        DriverNode simdiki = head;
        int i = 0;
        while (simdiki != null) {
            dizi[i++] = simdiki.driver;
            simdiki = simdiki.next;
        }
        return dizi;
    }

    // Listeyi sıra numarasıyla yazdırır
    public void printList() {
        if (head == null) {
            System.out.println("Liste bos!");
            return;
        }
        DriverNode simdiki = head;
        int sira = 1;
        while (simdiki != null) {
            Driver d = simdiki.driver;
            // takimsiz pilotta sozlesme yerine "yok" yazilir
            String sozlesme = (d.getTeam() == null) ? "yok" : d.getContractYears() + " yil";
            System.out.printf("%d. %s | %s | Rating: %d | Takim: %s | Sozlesme: %s%n",
                    sira, d.getId(), d.getName(), d.getRaceRating(), d.getTeamName(), sozlesme);
            simdiki = simdiki.next;
            sira++;
        }
    }
}
