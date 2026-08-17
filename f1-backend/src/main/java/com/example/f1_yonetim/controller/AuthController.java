package com.example.f1_yonetim.controller;

import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.TeamRepository;
import com.example.f1_yonetim.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final TeamRepository teamRepository;
    private final JwtUtil jwtUtil; // 🔑 Token makinemizi buraya çağırıyoruz

    public AuthController(TeamRepository teamRepository, JwtUtil jwtUtil) {
        this.teamRepository = teamRepository;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login/admin")
    public ResponseEntity<?> loginAdmin(@RequestBody Map<String, String> request) {
        String password = request.get("password");

        if ("admin123".equals(password)) {
            // 1. Şifre doğruysa ADMIN yetkisiyle Token Üret
            String token = jwtUtil.generateToken("ADMIN", null);

            // 2. Token'ı Frontend'e JSON olarak gönder
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("role", "ADMIN");

            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Hatalı Admin Şifresi!");
    }

    @PostMapping("/login/principal")
    public ResponseEntity<?> loginPrincipal(@RequestBody Map<String, String> request) {
        try {
            Long teamId = Long.parseLong(request.get("teamId"));
            String password = request.get("password");

            Team team = teamRepository.findById(teamId).orElse(null);

            if (team == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Takım bulunamadı!");
            }

            // Şifre kontrolü
            if (team.getPrincipalPassword() != null && team.getPrincipalPassword().equals(password)) {

                // 1. Şifre doğruysa PRINCIPAL yetkisiyle ve Takım ID'si ile Token Üret
                String token = jwtUtil.generateToken("PRINCIPAL", String.valueOf(teamId));

                // 2. Hem Token'ı hem de Takım bilgilerini Frontend'e gönder
                Map<String, Object> response = new HashMap<>();
                response.put("token", token);
                response.put("team", team);

                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Hatalı Takım Patronu Şifresi!");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Geçersiz istek formatı!");
        }
    }
}