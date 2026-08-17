package com.example.f1_yonetim.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "teams")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Double budget = 215000000.0;

    private String hqLocation;
    private String teamPrincipal = "Takım Patronu Yok!";

    // 🔒 YENİ EKLENEN ŞİFRE ALANI
    private String principalPassword;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<Driver> drivers = new ArrayList<>();

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private List<CarPart> parts = new ArrayList<>();

    public Team() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getBudget() { return budget; }
    public void setBudget(Double budget) { this.budget = budget; }

    public String getHqLocation() { return hqLocation; }
    public void setHqLocation(String hqLocation) { this.hqLocation = hqLocation; }

    public String getTeamPrincipal() { return teamPrincipal; }
    public void setTeamPrincipal(String teamPrincipal) { this.teamPrincipal = teamPrincipal; }

    // 🔒 YENİ EKLENEN GETTER VE SETTER METOTLARI
    public String getPrincipalPassword() { return principalPassword; }
    public void setPrincipalPassword(String principalPassword) { this.principalPassword = principalPassword; }

    public List<Driver> getDrivers() { return drivers; }
    public void setDrivers(List<Driver> drivers) { this.drivers = drivers; }

    public List<CarPart> getParts() { return parts; }
    public void setParts(List<CarPart> parts) { this.parts = parts; }
}