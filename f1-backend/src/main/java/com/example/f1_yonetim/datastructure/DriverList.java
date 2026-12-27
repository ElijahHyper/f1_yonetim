package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;

// Pilotlari tutan tek yonlu bagli liste
public class DriverList {

    private DriverNode head; // ilk dugum
    private DriverNode tail; // son dugum
    private int size;        // eleman sayisi

    // Sona ekler; ayni kodlu pilot varsa eklemez
    public boolean addDriver(Driver driver) {
        if (driver == null || driver.getId() == null) {
            throw new IllegalArgumentException("Pilot ve pilot kodu bos olamaz!");
        }
        if (findDriver(driver.getId()) != null) {
            return false; // ayni kod zaten listede var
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
            tail.next = yeni;     // eski son dugum yeniye baglanir
            tail = yeni;          // tail artik yeni dugum
        }
        size++;
    }

    // Koda gore siler (buyuk/kucuk harf fark etmez), silineni dondurur
    public Driver removeDriver(String id) {
        if (id == null) {
            return null;
        }
        DriverNode onceki = null;
        DriverNode simdiki = head;
        while (simdiki != null) {
            if (simdiki.driver.getId().equalsIgnoreCase(id)) {
                if (onceki == null) {          // bastaki eleman
                    head = simdiki.next;
                } else {                       // ortadaki veya sondaki eleman
                    onceki.next = simdiki.next;
                }
                if (simdiki == tail) {         // sondaysa tail de geri cekilir
                    tail = onceki;
                }
                simdiki.next = null;
                size--;
                return simdiki.driver;
            }
            onceki = simdiki;
            simdiki = simdiki.next;
        }
        return null; // bulunamadi
    }

    // Koda gore arar, bulamazsa null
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

    // Ilk dugumu dondurur (sadece ayni paket, siralama icin)
    DriverNode getHead() {
        return head;
    }

    // Verilen pilotlardan yeni bir liste kurar (tekrar kontrolu yapmaz)
    public static DriverList of(Iterable<Driver> drivers) {
        DriverList liste = new DriverList();
        for (Driver d : drivers) {
            liste.append(d);
        }
        return liste;
    }

    // Listedeki pilotlari sirayla diziye aktarir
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

    // Listeyi sira numarasiyla yazdirir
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
