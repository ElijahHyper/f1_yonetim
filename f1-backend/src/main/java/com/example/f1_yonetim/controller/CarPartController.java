package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.model.CarPart;
import com.example.f1_yonetim.model.PartType;
import com.example.f1_yonetim.service.CarPartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/teams/{teamId}/parts")
public class CarPartController {

    private final CarPartService carPartService;

    public CarPartController(CarPartService carPartService) {
        this.carPartService = carPartService;
    }

    @PostMapping("/upgrade")
    public CarPart upgradePart(@PathVariable Long teamId, @RequestParam PartType partType) {
        return carPartService.upgradePart(teamId, partType);
    }
}