package com.app.mapper;

import com.app.entity.Genre;
import com.app.payload.dto.GenreDTO;

import java.util.stream.Collectors;

public class GenreMapper {

    public static GenreDTO toDTO(Genre savedGenre) {
        if (savedGenre == null) {
            return null;
        }

        GenreDTO dto = GenreDTO.builder()
                .id(savedGenre.getId())
                .code(savedGenre.getCode())
                .name(savedGenre.getName())
                .description(savedGenre.getDescription())
                .displayOrder(savedGenre.getDisplayOrder())
                .active(savedGenre.getActive())
                .createAt(savedGenre.getCreatedAt())
                .updateAt(savedGenre.getUpdatedAt())
                .build();

        if (savedGenre.getParentGenere() != null) {
            dto.setParentGenreId(savedGenre.getParentGenere().getId());
            dto.setParentGenreName(savedGenre.getParentGenere().getName());
        }

        if (savedGenre.getSubGenres() != null && !savedGenre.getSubGenres().isEmpty()) {
            dto.setSubGenre(savedGenre.getSubGenres().stream()
                    .filter(subGenre -> subGenre.getActive())
                    .map(subGenre -> toDTO(subGenre)).collect(Collectors.toList()));
        }
//        dto.setBookCount((long) (savedGenre.get));
        return dto;
    }
}

