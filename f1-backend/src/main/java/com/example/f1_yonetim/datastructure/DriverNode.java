package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;

// Bagli liste dugumu (public degil, sadece ayni paket gorebilir)
class DriverNode {

    final Driver driver; // dugumdeki pilot
    DriverNode next;     // sonraki dugume baglanti

    DriverNode(Driver driver) {
        this.driver = driver;
        this.next = null;
    }
}
