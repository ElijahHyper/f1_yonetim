package com.example.f1_yonetim.datastructure;

// Bagli liste tabanli yigin (LIFO: son giren ilk cikar)
public class ReleaseStack {

    // Yigin dugumu (disaridan gorunmez)
    private static class Node {
        ReleaseRecord record;
        Node next;

        Node(ReleaseRecord record) {
            this.record = record;
            this.next = null;
        }
    }

    private Node top; // en ustteki dugum (ekleme ve cikarma buradan)
    private int size;

    // Tepeye ekler
    public void push(ReleaseRecord record) {
        if (record == null) {
            throw new IllegalArgumentException("Kayit bos olamaz!");
        }
        Node yeni = new Node(record);
        yeni.next = top; // yeni dugum eski tepeye baglanir
        top = yeni;      // top artik yeni dugum
        size++;
    }

    // Tepedekini cikarir, bos ise null
    public ReleaseRecord pop() {
        if (top == null) {
            return null;
        }
        ReleaseRecord kayit = top.record;
        top = top.next;  // top bir asagi iner
        size--;
        return kayit;
    }

    // Cikarmadan tepedekine bakar, bos ise null
    public ReleaseRecord peek() {
        if (top == null) {
            return null;
        }
        return top.record;
    }

    // Yigindaki kayitlari tepeden asagi diziye aktarir
    public ReleaseRecord[] toArray() {
        ReleaseRecord[] dizi = new ReleaseRecord[size];
        Node simdiki = top;
        int i = 0;
        while (simdiki != null) {
            dizi[i++] = simdiki.record;
            simdiki = simdiki.next;
        }
        return dizi;
    }

    public int size() {
        return size;
    }

    // Tepeden asagi yazdirir (ilk yazilan en son eklenen)
    public void printStack() {
        if (top == null) {
            System.out.println("Yigin bos!");
            return;
        }
        Node simdiki = top;
        int sira = 1;
        while (simdiki != null) {
            System.out.println(sira + ". " + simdiki.record + (sira == 1 ? "  <- TEPE" : ""));
            simdiki = simdiki.next;
            sira++;
        }
    }
}
