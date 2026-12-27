package com.example.f1_yonetim.datastructure;

// Pilotlari raceRating'e göre büyükten küçüğe sıralayan Merge Sort
public class DriverSorter {

    // Kaynağı bozmadan sıralı liste oluşturur
    public static DriverList sortByRating(DriverList source) {
        DriverList sonuc = new DriverList();
        if (source == null || source.getHead() == null) {
            return sonuc;
        }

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

        // Kopyayı sıralar sonra append ile yeni listeye aktarır
        DriverNode sirali = mergeSort(kopyaHead);
        while (sirali != null) {
            sonuc.append(sirali.driver);
            sirali = sirali.next;
        }
        return sonuc;
    }

    // Böler, sıralar ve birleştirir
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

    // Slow/fast ile orta düğümü bulur
    private static DriverNode findMiddle(DriverNode head) {
        DriverNode slow = head;
        DriverNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // İki sıralı listeyi döngüyle birlestirir
    private static DriverNode merge(DriverNode left, DriverNode right) {
        DriverNode dummy = new DriverNode(null);
        DriverNode tail = dummy;

        while (left != null && right != null) {
            // eşitlikte soldan alınır
            if (left.driver.getRaceRating() >= right.driver.getRaceRating()) {
                tail.next = left;
                left = left.next;
            } else {
                tail.next = right;
                right = right.next;
            }
            tail = tail.next;
        }

        // Sona kalan parça olduğu gibi sona eklenir
        tail.next = (left != null) ? left : right;
        return dummy.next;
    }
}
