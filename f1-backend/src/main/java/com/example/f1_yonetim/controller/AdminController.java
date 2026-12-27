package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.datastructure.ReleaseRecord;
import com.example.f1_yonetim.datastructure.TransferRequest;
import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.DriverRepository;
import com.example.f1_yonetim.service.AdminService;
import com.example.f1_yonetim.service.TransferOfficeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/domenicali")
public class AdminController {

    private final AdminService adminService;
    private final DriverRepository driverRepository;
    private final TransferOfficeService transferOfficeService;

    public AdminController(AdminService adminService,
                           DriverRepository driverRepository,
                           TransferOfficeService transferOfficeService) {
        this.adminService = adminService;
        this.driverRepository = driverRepository;
        this.transferOfficeService = transferOfficeService;
    }

    @GetMapping
    public String getAdminDashboard() {
        return "👑 STEFANO DOMENICALI - F1 YÖNETİM PANELİ AÇIK\n" +
                "----------------------------------------------\n" +
                "Kullanılabilir İşlemler:\n" +
                "- POST /admin/domenicali/assign-principal/{teamId}?principalName=...&password=...\n" +
                "- POST /admin/domenicali/set-password/{teamId}?password=...\n" + // <-- YENİ EKLENDİ
                "- POST /admin/domenicali/fine-team/{teamId}?penaltyAmount=...&reason=...\n" +
                "- POST /admin/domenicali/add-budget/{teamId}?amount=...&reason=...\n" +
                "- POST /admin/domenicali/reset-season-budgets?newSeasonBudgetCap=...\n" +
                "- DELETE /admin/domenicali/expel-team/{teamId}\n" +
                "- POST /admin/domenicali/add-driver\n" +
                "- DELETE /admin/domenicali/delete-driver/{driverId}\n" +
                "- GET /admin/domenicali/transfer-queue\n" +
                "- POST /admin/domenicali/process-transfer\n" +
                "- GET /admin/domenicali/release-stack\n" +
                "- POST /admin/domenicali/undo-release";
    }

    // 📋 Bekleyen transfer tekliflerini sirayla listeler
    @GetMapping("/transfer-queue")
    public TransferRequest[] getTransferQueue() {
        return transferOfficeService.getPendingOffers();
    }

    // ▶️ Siradaki transfer teklifini isler
    @PostMapping("/process-transfer")
    public String processTransfer() {
        return transferOfficeService.processNextOffer();
    }

    // 🗂️ Kovma kayitlarini (yigin) tepeden asagi listeler
    @GetMapping("/release-stack")
    public ReleaseRecord[] getReleaseStack() {
        return transferOfficeService.getReleaseRecords();
    }

    // ↩️ Son kovmayi geri alir
    @PostMapping("/undo-release")
    public String undoRelease() {
        return transferOfficeService.undoLastRelease();
    }

    // 🔒 YENİ PATRON ATAMA (Ad + Şifre ile)
    @PostMapping("/assign-principal/{teamId}")
    public Team assignPrincipal(
            @PathVariable Long teamId,
            @RequestParam String principalName,
            @RequestParam String password) {
        return adminService.assignPrincipal(teamId, principalName, password);
    }

    // 🔑 MEVCUT PATRONA SADECE ŞİFRE ATA / SIFIRLA (YENİ EKLENEN KISIM)
    @PostMapping("/set-password/{teamId}")
    public Team setPrincipalPassword(@PathVariable Long teamId, @RequestParam String password) {
        return adminService.setPrincipalPassword(teamId, password);
    }

    @PostMapping("/fine-team/{teamId}")
    public Team fineTeam(@PathVariable Long teamId, @RequestParam Double penaltyAmount, @RequestParam String reason) {
        return adminService.fineTeam(teamId, penaltyAmount, reason);
    }

    @PostMapping("/add-budget/{teamId}")
    public Team addBudgetToTeam(@PathVariable Long teamId, @RequestParam Double amount, @RequestParam String reason) {
        return adminService.addBudgetToTeam(teamId, amount, reason);
    }

    @PostMapping("/reset-season-budgets")
    public String resetSeasonBudgets(@RequestParam(defaultValue = "215000000") Double newSeasonBudgetCap) {
        return adminService.resetSeasonBudgets(newSeasonBudgetCap);
    }

    @DeleteMapping("/expel-team/{teamId}")
    public String expelTeam(@PathVariable Long teamId) {
        return adminService.expelTeam(teamId);
    }

    // 🏎️ Yeni Pilot Ekleme
    @PostMapping("/add-driver")
    public ResponseEntity<?> addDriver(@RequestBody Driver newDriver) {
        newDriver.setId(newDriver.getId().toUpperCase());
        if (driverRepository.existsById(newDriver.getId())) {
            return ResponseEntity.badRequest().body("Bu pilot kodu (" + newDriver.getId() + ") zaten sistemde kayitli!");
        }
        newDriver.setSalary(0.0);
        newDriver.setContractYears(0);
        newDriver.setTeam(null);

        driverRepository.save(newDriver);
        return ResponseEntity.ok(newDriver);
    }

    // 🗑️ Pilot Silme
    @DeleteMapping("/delete-driver/{driverId}")
    public ResponseEntity<?> deleteDriver(@PathVariable String driverId) {
        String id = driverId.toUpperCase();
        if (!driverRepository.existsById(id)) {
            return ResponseEntity.badRequest().body("Pilot bulunamadi: " + id);
        }
        driverRepository.deleteById(id);
        return ResponseEntity.ok("Pilot basariyla silindi.");
    }
}
