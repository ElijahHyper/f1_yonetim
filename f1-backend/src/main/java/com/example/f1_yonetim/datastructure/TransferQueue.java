package com.example.f1_yonetim.datastructure;

// Bağlı liste tabanli queue
public class TransferQueue {

    private static class Node {
        TransferRequest request;
        Node next;

        Node(TransferRequest request) {
            this.request = request;
            this.next = null;
        }
    }

    private Node front; // ilk gelen istek
    private Node rear;  // son gelen istek
    private int size;

    // Kuyruğun sonuna ekler
    public void enqueue(TransferRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Istek bos olamaz!");
        }
        Node yeni = new Node(request);
        if (rear == null) {           // kuyruk boş
            front = yeni;
            rear = yeni;
        } else {
            rear.next = yeni;         // eski rear yeniye bağlanır
            rear = yeni;              // rear artık yeni düğüm
        }
        size++;
    }

    // Kuyruğun başındakini çıkarır
    public TransferRequest dequeue() {
        if (front == null) {
            return null;
        }
        TransferRequest istek = front.request;
        front = front.next;           // front bir ileri kayar
        if (front == null) {
            rear = null;
        }
        size--;
        return istek;
    }

    // Çıkarmadan baştaki isteğe bakar
    public TransferRequest peek() {
        if (front == null) {
            return null;
        }
        return front.request;
    }

    // Kuyruktaki istekleri sırayla diziye aktarır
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

    // Kuyruktaki istekleri sırayla yazdırır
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
