package com.example.f1_yonetim.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "car_parts")
public class CarPart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PartType partType;

    private int level = 1;
    private double performancePoints = 50.0;

    private String supplier;

    @ManyToOne
    @JoinColumn(name = "team_id")
    @JsonIgnore
    private Team team;

    public CarPart() {}

    public CarPart(PartType partType, Team team) {
        this.partType = partType;
        this.team = team;
    }

    @JsonProperty("versionName")
    public String getVersionName() {
        if (partType == PartType.POWER_UNIT && supplier != null) {
            return supplier + " v" + level;
        }

        if (team != null) {
            return team.getName() + " " + partType.name() + " v" + level;
        }

        return partType.name() + " v" + level;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public PartType getPartType() { return partType; }
    public void setPartType(PartType partType) { this.partType = partType; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public double getPerformancePoints() { return performancePoints; }
    public void setPerformancePoints(double performancePoints) { this.performancePoints = performancePoints; }

    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    public Team getTeam() { return team; }
    public void setTeam(Team team) { this.team = team; }
}