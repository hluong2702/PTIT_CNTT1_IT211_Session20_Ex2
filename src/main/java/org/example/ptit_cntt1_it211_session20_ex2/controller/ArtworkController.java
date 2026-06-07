package org.example.ptit_cntt1_it211_session20_ex2.controller;

import lombok.RequiredArgsConstructor;
import org.example.ptit_cntt1_it211_session20_ex2.dto.ArtworkDTO;
import org.example.ptit_cntt1_it211_session20_ex2.service.ArtworkService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkService artworkService;

    @GetMapping
    public ResponseEntity<List<ArtworkDTO>> getAllArtworks() {
        return ResponseEntity.ok(artworkService.getAllArtworks());
    }
}