package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.dto.OfferRequest;
import com.example.f1_yonetim.service.TransferOfficeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/offers")
public class ContractController {

    private final TransferOfficeService transferOfficeService;

    public ContractController(TransferOfficeService transferOfficeService) {
        this.transferOfficeService = transferOfficeService;
    }

    @PostMapping("/make-offer")
    public String makeOfferToDriver(@RequestBody OfferRequest offer) {
        return transferOfficeService.submitOffer(offer);
    }
}
