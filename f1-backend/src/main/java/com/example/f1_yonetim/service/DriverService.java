package com.example.f1_yonetim.service;

import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.repository.DriverRepository;
import org.springframework.stereotype.Service;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public String getRemainingContractTime(String driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Pilot bulunamadı!"));

        Integer contractYears = driver.getContractYears();

        return switch (contractYears != null ? contractYears : 0) {
            case 0 -> driver.getName() + " aktif sözleşmeye sahip değil.";

            default -> String.format(
                    "%s isimli pilotun %d yıllık aktif sözleşmesi bulunmaktadır.",
                    driver.getName(),
                    contractYears
            );
        };
    }
}