package org.example.ptit_cntt1_it211_session20_ex2.service;

import lombok.RequiredArgsConstructor;
import org.example.ptit_cntt1_it211_session20_ex2.dto.ArtworkDTO;
import org.example.ptit_cntt1_it211_session20_ex2.entity.Artwork;
import org.example.ptit_cntt1_it211_session20_ex2.repository.ArtworkRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;

    public List<ArtworkDTO> getAllArtworks() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        
        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        List<Artwork> allArtworks = artworkRepository.findAll();

        return allArtworks.stream()
                .filter(artwork -> {
                    if (roles.contains("ROLE_ADMIN")) {
                        return true;
                    }
                    if (roles.contains("ROLE_ARTIST")) {
                        return artwork.isPublished() || 
                               (artwork.getOwner() != null && artwork.getOwner().getUsername().equals(currentUsername));
                    }
                    return artwork.isPublished();
                })
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ArtworkDTO convertToDTO(Artwork artwork) {
        return ArtworkDTO.builder()
                .id(artwork.getId())
                .title(artwork.getTitle())
                .description(artwork.getDescription())
                .isPublished(artwork.isPublished())
                .ownerUsername(artwork.getOwner() != null ? artwork.getOwner().getUsername() : null)
                .build();
    }
}