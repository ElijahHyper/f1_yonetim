package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.dto.OfferRequest;
import com.example.f1_yonetim.model.CarPart;
import com.example.f1_yonetim.model.PartType;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.service.TeamPrincipalService;
import com.example.f1_yonetim.service.TransferOfficeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/principals/{teamId}")
public class TeamPrincipalController {

    private final TeamPrincipalService principalService;
    private final TransferOfficeService transferOfficeService;

    public TeamPrincipalController(TeamPrincipalService principalService,
                                   TransferOfficeService transferOfficeService) {
        this.principalService = principalService;
        this.transferOfficeService = transferOfficeService;
    }

    @GetMapping("/dashboard")
    public Team getDashboard(@PathVariable Long teamId) {
        return principalService.getPrincipalDashboard(teamId);
    }

    @PostMapping("/upgrade-part")
    public CarPart upgradePart(@PathVariable Long teamId, @RequestParam PartType partType) {
        return principalService.upgradePart(teamId, partType);
    }

    @PostMapping("/make-offer")
    public String makeOffer(@PathVariable Long teamId, @RequestBody OfferRequest offer) {
        offer.setTeamId(teamId);
        return transferOfficeService.submitOffer(offer);
    }

    @PostMapping("/fire-driver/{driverId}")
    public String fireDriver(@PathVariable Long teamId, @PathVariable String driverId) {
        return transferOfficeService.fireDriver(teamId, driverId);
    }
}
