package com.example.f1_yonetim.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "drivers")
public class Driver {

    @Id
    private String id;

    private String name;
    private int raceRating;

    private double expectedSalary;

    private double salary = 0.0;

    private Integer contractYears = 0;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "team_id")
    @JsonIgnore
    private Team team;

    public Driver() {}

    public Driver(String id, String name, int raceRating, double expectedSalary) {
        this.id = id;
        this.name = name;
        this.raceRating = raceRating;
        this.expectedSalary = expectedSalary;
        this.salary = 0.0;
        this.contractYears = 0;
        this.team = null;
    }

    @JsonProperty(value = "team", access = JsonProperty.Access.READ_ONLY)
    public String getTeamName() {
        return (team != null) ? team.getName() : "Free Agent";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRaceRating() {
        return raceRating;
    }

    public void setRaceRating(int raceRating) {
        this.raceRating = raceRating;
    }

    public double getExpectedSalary() {
        return expectedSalary;
    }

    public void setExpectedSalary(double expectedSalary) {
        this.expectedSalary = expectedSalary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Integer getContractYears() {
        return contractYears;
    }

    public void setContractYears(Integer contractYears) {
        this.contractYears = contractYears;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }
}