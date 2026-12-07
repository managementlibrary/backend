package com.app.service.impl;

import com.app.entity.Genre;
import com.app.mapper.GenreMapper;
import com.app.payload.dto.GenreDTO;
import com.app.repository.GenreRepository;
import com.app.service.GenreService;
import org.springframework.stereotype.Service;

@Service
public class GenreServiceImpl implements GenreService {

    private final GenreRepository genreRepository;

    public GenreServiceImpl(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    @Override
    public GenreDTO createGenre(GenreDTO genreDTO) {
        Genre genre = Genre.builder()
                .code(genreDTO.getCode())
                .name(genreDTO.getName())
                .description(genreDTO.getDescription())
                .displayOrder(genreDTO.getDisplayOrder())
                .active(true)
                .build();

        if (genreDTO.getParentGenreId() != null) {
            Genre parentGenre = genreRepository.findById(genreDTO.getParentGenreId()).get();
            genre.setParentGenere(parentGenre);
        }
        Genre savedGenre = genreRepository.save(genre);

        GenreDTO dto = GenreMapper.toDTO(savedGenre);
        return dto;
    }
}
