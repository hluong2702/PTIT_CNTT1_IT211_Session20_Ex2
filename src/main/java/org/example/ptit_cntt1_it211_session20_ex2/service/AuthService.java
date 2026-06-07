package org.example.ptit_cntt1_it211_session20_ex2.service;

import lombok.RequiredArgsConstructor;
import org.example.ptit_cntt1_it211_session20_ex2.dto.AuthRequest;
import org.example.ptit_cntt1_it211_session20_ex2.dto.AuthResponse;
import org.example.ptit_cntt1_it211_session20_ex2.entity.Account;
import org.example.ptit_cntt1_it211_session20_ex2.entity.TokenSession;
import org.example.ptit_cntt1_it211_session20_ex2.repository.AccountRepository;
import org.example.ptit_cntt1_it211_session20_ex2.repository.TokenSessionRepository;
import org.example.ptit_cntt1_it211_session20_ex2.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AccountRepository accountRepository;
    private final TokenSessionRepository tokenSessionRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        var user = accountRepository.findByUsername(request.getUsername())
                .orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        var refreshToken = jwtService.generateRefreshToken(user);
        saveUserToken(user, refreshToken);
        return AuthResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .build();
    }

    private void saveUserToken(Account account, String refreshToken) {
        var token = TokenSession.builder()
                .account(account)
                .refreshTokenValue(refreshToken)
                .isExpired(false)
                .isRevoked(false)
                .build();
        tokenSessionRepository.save(token);
    }

    public AuthResponse refreshToken(String refreshToken) {
        var tokenSession = tokenSessionRepository.findByRefreshTokenValue(refreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));
        
        if (tokenSession.isRevoked() || tokenSession.isExpired()) {
            throw new RuntimeException("Refresh token is invalid");
        }

        var username = jwtService.extractUsername(refreshToken);
        var user = accountRepository.findByUsername(username).orElseThrow();
        
        var accessToken = jwtService.generateToken(user);
        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public void logout() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetails userDetails) {
            var user = accountRepository.findByUsername(userDetails.getUsername()).orElseThrow();
            List<TokenSession> validTokens = tokenSessionRepository.findAllByAccountAndIsRevokedFalse(user);
            
            // Use Stream API to revoke tokens
            validTokens.stream().forEach(token -> {
                token.setRevoked(true);
                token.setExpired(true);
            });
            tokenSessionRepository.saveAll(validTokens);
        }
    }
}