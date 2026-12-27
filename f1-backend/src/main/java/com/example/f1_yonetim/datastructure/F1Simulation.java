package com.example.f1_yonetim.datastructure;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;

// Veri yapilarini Spring olmadan denemek icin giris noktasi
public class F1Simulation {

    public static void main(String[] args) {
        runListScenario();
        System.out.println();
        runQueueScenario();
        System.out.println();
        runStackScenario();
        System.out.println();
        runSystemScenario();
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

    static void runStackScenario() {
        ReleaseStack yigin = new ReleaseStack();
        long simdi = System.currentTimeMillis();

        // 5 ayrilma kaydi, aralari birer saniye
        yigin.push(new ReleaseRecord("STR", "Aston Martin", simdi));
        yigin.push(new ReleaseRecord("GAS", "Alpine", simdi + 1000));
        yigin.push(new ReleaseRecord("LAW", "Racing Bulls", simdi + 2000));
        yigin.push(new ReleaseRecord("OCO", "Haas F1 Team", simdi + 3000));
        yigin.push(new ReleaseRecord("PER", "Cadillac F1 Team", simdi + 4000));

        System.out.println("--- Ayrilma Yigini (" + yigin.size() + " kayit) ---");
        yigin.printStack();

        // peek: cikarmadan tepeye bakar -> "geri alinacak son kisi"
        ReleaseRecord tepe = yigin.peek();
        System.out.println("\nTepe (son ayrilan): " + (tepe != null ? tepe : "yok"));

        // son 2 kaydi geri al (LIFO)
        System.out.println("\n--- Geri Alinan 2 Kayit ---");
        for (int i = 0; i < 2; i++) {
            System.out.println("Geri alindi: " + yigin.pop());
        }

        System.out.println("\n--- Kalan Yigin (" + yigin.size() + " kayit) ---");
        yigin.printStack();
    }

    static void runSystemScenario() {
        // 1. Takimlar ve 10 pilot (bu sirayla)
        Team ferrari = takim("Ferrari");
        Team redBull = takim("Red Bull Racing");
        Team williams = takim("Williams");

        F1System sistem = new F1System(ferrari, redBull, williams);

        sistem.addDriver(sozlesmeliPilot("LEC", "Charles Leclerc", 90, ferrari, 3));
        sistem.addDriver(sozlesmeliPilot("HAM", "Lewis Hamilton", 92, ferrari, 2));
        sistem.addDriver(sozlesmeliPilot("VER", "Max Verstappen", 96, redBull, 4));
        sistem.addDriver(sozlesmeliPilot("HAD", "Isack Hadjar", 78, redBull, 2));
        sistem.addDriver(sozlesmeliPilot("SAI", "Carlos Sainz", 88, williams, 2));
        sistem.addDriver(sozlesmeliPilot("ALB", "Alexander Albon", 84, williams, 2));
        sistem.addDriver(serbestPilot("VET", "Sebastian Vettel", 89));
        sistem.addDriver(serbestPilot("TSU", "Yuki Tsunoda", 82));
        sistem.addDriver(serbestPilot("ROS", "Nico Rosberg", 88));
        sistem.addDriver(serbestPilot("RIC", "Daniel Ricciardo", 81));

        // 2. 5 transfer istegi
        long simdi = System.currentTimeMillis();
        sistem.addTransferRequest(new TransferRequest("VET", "Red Bull Racing", simdi));
        sistem.addTransferRequest(new TransferRequest("TSU", "Red Bull Racing", simdi + 1000));
        sistem.addTransferRequest(new TransferRequest("ROS", "Williams", simdi + 2000));
        sistem.addTransferRequest(new TransferRequest("LEC", "Ferrari", simdi + 3000));
        sistem.addTransferRequest(new TransferRequest("RIC", "Ferrari", simdi + 4000));

        // 3. 2 ayrilik: once HAD, sonra ALB
        System.out.println("--- Ayrilmalar ---");
        System.out.println(sistem.releaseDriver("HAD", simdi + 5000));
        System.out.println(sistem.releaseDriver("ALB", simdi + 6000));

        // 4. 4 istegi isle
        System.out.println("\n--- Islenen 4 Istek ---");
        for (int i = 0; i < 4; i++) {
            System.out.println(sistem.processTransferRequest());
        }

        // 5. Sistem durumu ve ratinge gore sirali pilotlar
        System.out.println("\n--- Sistem Durumu ---");
        sistem.printSystemState();

        System.out.println("\n--- Ratinge Gore Sirali Pilotlar ---");
        sistem.printDriversByRating();

        // 6. Ek: undo sonrasi ROS'u ayir, tekrar undo
        System.out.println("\n--- Undo Denemesi 1 ---");
        System.out.println(sistem.undoLastRelease()); // tepe ALB; Williams dolu -> geri alinmaz

        System.out.println("\n--- ROS Ayrilir ---");
        System.out.println(sistem.releaseDriver("ROS", simdi + 7000));

        System.out.println("\n--- Undo Denemesi 2 ---");
        System.out.println(sistem.undoLastRelease()); // tepe ROS; Williams'ta koltuk var -> geri doner

        System.out.println("\n--- Son Ayrilma Yigini ---");
        sistem.printReleaseStack();
    }

    private static Team takim(String ad) {
        Team t = new Team();
        t.setName(ad);
        return t;
    }

    // Takima bagli pilot (iki yon de kurulur: pilot->takim, takim->pilotlar)
    private static Driver sozlesmeliPilot(String id, String name, int rating, Team takim, int yil) {
        Driver d = new Driver(id, name, rating, 0.0);
        d.setTeam(takim);
        d.setContractYears(yil);
        takim.getDrivers().add(d);
        return d;
    }

    // Takimsiz (Free Agent) pilot
    private static Driver serbestPilot(String id, String name, int rating) {
        return new Driver(id, name, rating, 0.0);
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
