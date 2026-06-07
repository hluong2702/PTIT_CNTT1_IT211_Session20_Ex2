package org.example.ptit_cntt1_it211_session20_ex2.controller;

import lombok.RequiredArgsConstructor;
import org.example.ptit_cntt1_it211_session20_ex2.dto.AuthRequest;
import org.example.ptit_cntt1_it211_session20_ex2.dto.AuthResponse;
import org.example.ptit_cntt1_it211_session20_ex2.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gallery/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestParam String refreshToken) {
        return ResponseEntity.ok(authService.refreshToken(refreshToken));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        authService.logout();
        return ResponseEntity.ok().build();
    }
}