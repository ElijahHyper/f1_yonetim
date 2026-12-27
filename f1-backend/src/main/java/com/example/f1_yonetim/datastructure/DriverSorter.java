package com.example.f1_yonetim.datastructure;

// Pilotlari raceRating'e gore buyukten kucuge siralayan Merge Sort
public class DriverSorter {

    // Kaynagi bozmadan, sirali YENI liste dondurur
    public static DriverList sortByRating(DriverList source) {
        DriverList sonuc = new DriverList();
        if (source == null || source.getHead() == null) {
            return sonuc; // bos liste
        }

        // Kaynaktaki dugumleri degistirmemek icin ayni pilotlarla yeni dugumler kopyala
        DriverNode kopyaHead = null;
        DriverNode kopyaTail = null;
        DriverNode simdiki = source.getHead();
        while (simdiki != null) {
            DriverNode yeni = new DriverNode(simdiki.driver);
            if (kopyaHead == null) {
                kopyaHead = yeni;
                kopyaTail = yeni;
            } else {
                kopyaTail.next = yeni;
                kopyaTail = yeni;
            }
            simdiki = simdiki.next;
        }

        // Kopyayi sirala, sonra append ile yeni listeye aktar
        DriverNode sirali = mergeSort(kopyaHead);
        while (sirali != null) {
            sonuc.append(sirali.driver);
            sirali = sirali.next;
        }
        return sonuc;
    }

    // Bol, sirala, birlestir
    private static DriverNode mergeSort(DriverNode head) {
        if (head == null || head.next == null) {
            return head; // 0 veya 1 eleman zaten sirali
        }

        DriverNode orta = findMiddle(head);
        DriverNode sagHead = orta.next;
        orta.next = null; // listeyi sol ve sag olmak uzere ikiye ayir

        DriverNode sol = mergeSort(head);
        DriverNode sag = mergeSort(sagHead);
        return merge(sol, sag);
    }

    // Slow/fast isaretci ile orta dugumu bulur (cift listede ilk orta)
    private static DriverNode findMiddle(DriverNode head) {
        DriverNode slow = head;
        DriverNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Iki sirali listeyi donguyle birlestirir (buyukten kucuge)
    private static DriverNode merge(DriverNode left, DriverNode right) {
        DriverNode dummy = new DriverNode(null); // gecici bas dugumu
        DriverNode tail = dummy;

        while (left != null && right != null) {
            // esitlikte soldan aliriz -> eski sira korunur (stable)
            if (left.driver.getRaceRating() >= right.driver.getRaceRating()) {
                tail.next = left;
                left = left.next;
            } else {
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }

        // Artakalan parca oldugu gibi sona eklenir
        tail.next = (left != null) ? left : right;
        return dummy.next;
    }
}
