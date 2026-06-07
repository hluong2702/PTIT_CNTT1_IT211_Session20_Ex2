package org.example.ptit_cntt1_it211_session20_ex2.repository;

import org.example.ptit_cntt1_it211_session20_ex2.entity.Account;
import org.example.ptit_cntt1_it211_session20_ex2.entity.TokenSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository extends JpaRepository<TokenSession, Long> {
    Optional<TokenSession> findByRefreshTokenValue(String token);
    List<TokenSession> findAllByAccountAndIsRevokedFalse(Account account);
}