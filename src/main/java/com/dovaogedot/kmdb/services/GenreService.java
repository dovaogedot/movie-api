package com.dovaogedot.kmdb.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.dto.GenreMapper;
import com.dovaogedot.kmdb.dto.GenrePayload;
import com.dovaogedot.kmdb.dto.GenreProjection;
import com.dovaogedot.kmdb.repositories.GenreRepository;

import jakarta.transaction.Transactional;

import com.dovaogedot.kmdb.exceptions.ConflictingResourceException;
import com.dovaogedot.kmdb.exceptions.DeletionOfExistingRelationshipException;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;

@Service
public class GenreService {

    @Autowired
    private GenreRepository genreRepository;


    public Genre createGenre(Genre genre) {
        var conflictingEntity = genreRepository.findByName(genre.getName());

        if (conflictingEntity.isPresent()) {
            var id = conflictingEntity.get().getId();
            throw new ConflictingResourceException(id, "Genre with this name already exists");
        }

        return genreRepository.save(genre);
    }


    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }


    public Genre getGenreById(long id) {
        return genreRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }


    public List<Movie> getMoviesByGenreId(long id) {
        return genreRepository.findById(id)
                .map(x -> List.copyOf(x.getMovies()))
                .orElse(List.of());
    }


    @Transactional
    public Genre updateGenre(long genreId, Genre updates) {
        var genre = genreRepository.findById(genreId)
                .orElseThrow(ResourceNotFoundException::new);

        if (updates.getName() != null) {
            var withSameName = genreRepository.findByName(updates.getName());

            if (withSameName.isPresent()) {
                var id = withSameName.get().getId();
                throw new ConflictingResourceException(id, "Genre with this name already exists");
            }

            genre.setName(updates.getName());
        }

        return genre;
    }


    public void deleteGenre(long genreId) {
        var genre = genreRepository.findById(genreId)
                .orElseThrow(ResourceNotFoundException::new);
        

        if (!genre.getMovies().isEmpty()) {
            throw new DeletionOfExistingRelationshipException("movies");
        }

        
        genreRepository.deleteById(genreId);
    }
}
