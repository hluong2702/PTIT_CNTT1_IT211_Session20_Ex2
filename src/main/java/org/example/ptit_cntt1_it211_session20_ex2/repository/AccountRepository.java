package org.example.ptit_cntt1_it211_session20_ex2.repository;

import org.example.ptit_cntt1_it211_session20_ex2.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByUsername(String username);
}