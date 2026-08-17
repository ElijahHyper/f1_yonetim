package com.example.f1_yonetim.security;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtFilter implements Filter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String path = req.getRequestURI();

        // 🛡️ Sadece admin ve patron rotalarını korumaya al (login işlemleri açık kalsın)
        if (path.startsWith("/admin/") || path.startsWith("/principals/")) {

            // Tarayıcının önden gönderdiği CORS (Preflight) deneme isteklerine izin ver
            if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
                res.setStatus(HttpServletResponse.SC_OK);
                chain.doFilter(request, response);
                return;
            }

            String authHeader = req.getHeader("Authorization");

            // 1. İstekte token var mı kontrolü
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                res.getWriter().write("Erisim Reddedildi: Gecerli bir Token bulunamadi!");
                return;
            }

            // "Bearer " kelimesinden sonrasını (asıl tokeni) al
            String token = authHeader.substring(7);

            // 2. Token sahte mi veya süresi dolmuş mu kontrolü
            if (!jwtUtil.isTokenValid(token)) {
                res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                res.getWriter().write("Erisim Reddedildi: Gecersiz veya suresi dolmus Token!");
                return;
            }

            // 3. EKSTRA GÜVENLİK: Admin rotasına sadece ADMIN rolü girebilsin
            String role = jwtUtil.extractRole(token);
            if (path.startsWith("/admin/") && !"ADMIN".equals(role)) {
                res.setStatus(HttpServletResponse.SC_FORBIDDEN);
                res.getWriter().write("Yetki Hatasi: Bu islem icin ADMIN yetkisi gerekiyor!");
                return;
            }
        }

        // 🟢 Her şey yolundaysa isteğin geçmesine izin ver
        chain.doFilter(request, response);
    }
}