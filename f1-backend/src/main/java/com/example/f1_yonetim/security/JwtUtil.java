package com.example.f1_yonetim.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // 🔑 Şifreleme için gizli anahtarımız (Otelimizin mühürü). En az 256 bit (32 karakter) olmalı.
    private final String SECRET_KEY = "F1YonetimSistemiGizliAnahtariSuperGuvenli";
    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // ⏱️ Token Süresi: 24 Saat (Milisaniye cinsinden)
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    // 1. TOKEN ÜRETME (Giriş yapıldığında çalışır)
    public String generateToken(String role, String teamId) {
        io.jsonwebtoken.JwtBuilder builder = Jwts.builder()
                .setSubject(role) // Kimliği (ADMIN veya PRINCIPAL) içine yazıyoruz
                .setIssuedAt(new Date()) // Tokenın basıldığı an
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Ne zaman geçersiz olacağı
                .signWith(key, SignatureAlgorithm.HS256); // Şifreliyoruz

        // 🛡️ KRİTİK DÜZELTME: Eğer teamId null değilse ekle, null ise atla.
        // Aksi takdirde ADMIN girişinde null hatası (500) verir!
        if (teamId != null) {
            builder.claim("teamId", teamId);
        }

        return builder.compact();
    }

    // 2. TOKEN'DAN ROLÜ OKUMA (İstek geldiğinde içinden kimliğini çıkarır)
    public String extractRole(String token) {
        return getClaims(token).getSubject();
    }

    // 3. TOKEN'DAN TAKIM ID'SİNİ OKUMA
    public String extractTeamId(String token) {
        return getClaims(token).get("teamId", String.class);
    }

    // 4. TOKEN GEÇERLİ Mİ? (Süresi dolmuş mu veya sahte mi diye kontrol eder)
    public boolean isTokenValid(String token) {
        try {
            return !getClaims(token).getExpiration().before(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    // Ortak Çözücü Metot
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}