package org.example.ptit_cntt1_it211_session20_ex2.config;

import lombok.RequiredArgsConstructor;
import org.example.ptit_cntt1_it211_session20_ex2.entity.Account;
import org.example.ptit_cntt1_it211_session20_ex2.entity.Artwork;
import org.example.ptit_cntt1_it211_session20_ex2.entity.Role;
import org.example.ptit_cntt1_it211_session20_ex2.repository.AccountRepository;
import org.example.ptit_cntt1_it211_session20_ex2.repository.ArtworkRepository;
import org.example.ptit_cntt1_it211_session20_ex2.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final RoleRepository roleRepository;
    private final ArtworkRepository artworkRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role adminRole = roleRepository.save(Role.builder().roleName("ROLE_ADMIN").build());
        Role artistRole = roleRepository.save(Role.builder().roleName("ROLE_ARTIST").build());

        Account admin = Account.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles(Set.of(adminRole))
                .isActive(true)
                .build();
        accountRepository.save(admin);

        Account artist1 = Account.builder()
                .username("artist1")
                .password(passwordEncoder.encode("artist123"))
                .roles(Set.of(artistRole))
                .isActive(true)
                .build();
        accountRepository.save(artist1);

        Account artist2 = Account.builder()
                .username("artist2")
                .password(passwordEncoder.encode("artist123"))
                .roles(Set.of(artistRole))
                .isActive(true)
                .build();
        accountRepository.save(artist2);

        artworkRepository.save(Artwork.builder().title("Admin Masterpiece").description("Hidden admin art").isPublished(false).owner(admin).build());
        artworkRepository.save(Artwork.builder().title("Public Masterpiece").description("Public art").isPublished(true).owner(admin).build());
        
        artworkRepository.save(Artwork.builder().title("Artist 1 Private").description("Artist 1 draft").isPublished(false).owner(artist1).build());
        artworkRepository.save(Artwork.builder().title("Artist 1 Public").description("Artist 1 public art").isPublished(true).owner(artist1).build());
        
        artworkRepository.save(Artwork.builder().title("Artist 2 Private").description("Artist 2 draft").isPublished(false).owner(artist2).build());
        artworkRepository.save(Artwork.builder().title("Artist 2 Public").description("Artist 2 public art").isPublished(true).owner(artist2).build());
    }
}