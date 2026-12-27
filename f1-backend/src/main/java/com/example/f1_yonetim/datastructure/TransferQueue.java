package com.example.f1_yonetim.datastructure;

// Bagli liste tabanli kuyruk (FIFO: ilk giren ilk cikar)
public class TransferQueue {

    // Kuyruk dugumu (disaridan gorunmez)
    private static class Node {
        TransferRequest request;
        Node next;

        Node(TransferRequest request) {
            this.request = request;
            this.next = null;
        }
    }

    private Node front; // ilk gelen istek (cikis buradan)
    private Node rear;  // son gelen istek (ekleme buraya)
    private int size;

    // Kuyrugun sonuna ekler
    public void enqueue(TransferRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Istek bos olamaz!");
        }
        Node yeni = new Node(request);
        if (rear == null) {           // kuyruk bos
            front = yeni;
            rear = yeni;
        } else {
            rear.next = yeni;         // eski son yeniye baglanir
            rear = yeni;              // rear artik yeni dugum
        }
        size++;
    }

    // Kuyrugun basindakini cikarir, bos ise null
    public TransferRequest dequeue() {
        if (front == null) {
            return null;
        }
        TransferRequest istek = front.request;
        front = front.next;           // front bir ileri kayar
        if (front == null) {
            rear = null;              // son eleman da cikti, kuyruk bosaldi
        }
        size--;
        return istek;
    }

    // Cikarmadan bastaki istege bakar, bos ise null
    public TransferRequest peek() {
        if (front == null) {
            return null;
        }
        return front.request;
    }

    // Kuyruktaki istekleri sirayla diziye aktarir
    public TransferRequest[] toArray() {
        TransferRequest[] dizi = new TransferRequest[size];
        Node simdiki = front;
        int i = 0;
        while (simdiki != null) {
            dizi[i++] = simdiki.request;
            simdiki = simdiki.next;
        }
        return dizi;
    }

    public int size() {
        return size;
    }

    // Kuyruktaki istekleri sirayla yazdirir
    public void printQueue() {
        if (front == null) {
            System.out.println("Kuyruk bos!");
            return;
        }
        Node simdiki = front;
        int sira = 1;
        while (simdiki != null) {
            System.out.println(sira + ". " + simdiki.request);
            simdiki = simdiki.next;
            sira++;
        }
    }
}
