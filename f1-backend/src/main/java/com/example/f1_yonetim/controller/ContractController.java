package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.dto.OfferRequest;
import com.example.f1_yonetim.service.ContractService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/offers")
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    @PostMapping("/make-offer")
    public String makeOfferToDriver(@RequestBody OfferRequest offer) {
        return contractService.makeOfferToDriver(offer);
    }
}