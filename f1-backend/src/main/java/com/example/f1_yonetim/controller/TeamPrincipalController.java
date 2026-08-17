package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.dto.OfferRequest;
import com.example.f1_yonetim.model.CarPart;
import com.example.f1_yonetim.model.PartType;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.service.TeamPrincipalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/principals/{teamId}")
public class TeamPrincipalController {

    private final TeamPrincipalService principalService;

    public TeamPrincipalController(TeamPrincipalService principalService) {
        this.principalService = principalService;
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
        return principalService.makeOffer(teamId, offer);
    }

    @PostMapping("/fire-driver/{driverId}")
    public String fireDriver(@PathVariable Long teamId, @PathVariable String driverId) {
        return principalService.fireDriver(teamId, driverId);
    }
}