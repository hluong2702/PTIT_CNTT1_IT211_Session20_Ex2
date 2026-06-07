package org.example.ptit_cntt1_it211_session20_ex2.repository;

import org.example.ptit_cntt1_it211_session20_ex2.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(String roleName);
}