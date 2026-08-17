package com.example.f1_yonetim.dto;

public class OfferRequest {
    private Long teamId;
    private String driverId;
    private Double offeredSalary;
    private Integer contractYears;

    public OfferRequest() {}

    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }

    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }

    public Double getOfferedSalary() { return offeredSalary; }
    public void setOfferedSalary(Double offeredSalary) { this.offeredSalary = offeredSalary; }

    public Integer getContractYears() { return contractYears; }
    public void setContractYears(Integer contractYears) { this.contractYears = contractYears; }
}