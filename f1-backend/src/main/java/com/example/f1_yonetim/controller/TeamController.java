package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.TeamRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {

    private final TeamRepository teamRepository;

    public TeamController(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @GetMapping
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    @PostMapping
    public Team createTeam(@RequestBody Team team) {
        if (team.getBudget() != null && team.getBudget() > 215000000.0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "BÜTÇE SINIRI AŞILDI! Yeni eklenen bir takımın bütçesi $215.000.000'dan fazla olamaz."
            );
        }

        if (team.getBudget() == null) {
            team.setBudget(215000000.0);
        }

        return teamRepository.save(team);
    }
}