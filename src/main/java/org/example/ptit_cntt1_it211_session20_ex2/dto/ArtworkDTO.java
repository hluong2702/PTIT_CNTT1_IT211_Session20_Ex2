package org.example.ptit_cntt1_it211_session20_ex2.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ArtworkDTO {
    private Long id;
    private String title;
    private String description;
    private boolean isPublished;
    private String ownerUsername;
}