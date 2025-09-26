package com.dovaogedot.kmdb.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.dto.GenreDto;
import com.dovaogedot.kmdb.data.Genre;
import com.dovaogedot.kmdb.data.Movie;
import com.dovaogedot.kmdb.repositories.GenreRepository;

import jakarta.transaction.Transactional;

import com.dovaogedot.kmdb.exceptions.ConflictingResourceException;
import com.dovaogedot.kmdb.exceptions.DeletionOfExistingRelationshipException;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;

@Service
public class GenreService {

    @Autowired
    private GenreRepository genreRepository;


    public Genre createGenre(String name) throws ConflictingResourceException {
        var conflictingEntity = genreRepository.findByName(name);

        if (conflictingEntity.isPresent()) {
            var id = conflictingEntity.get().getId();
            throw new ConflictingResourceException(id, "Genre with this name already exists");
        }

        var genre = new Genre();
        genre.setName(name);

        return genreRepository.save(genre);
    }


    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }


    public Genre getGenreById(long id) throws ResourceNotFoundException {
        return genreRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }


    public List<Movie> getMoviesByGenreId(long id) {
        return genreRepository.findById(id)
                .map(x -> List.copyOf(x.getMovies()))
                .orElse(List.of());
    }


    @Transactional
    public Genre updateGenre(long genreId, GenreDto updates)
            throws ResourceNotFoundException, ConflictingResourceException {

        var genre = genreRepository.findById(genreId)
                .orElseThrow(ResourceNotFoundException::new);

        if (updates.name != null) {
            var withSameName = genreRepository.findByName(updates.name);

            if (withSameName.isPresent()) {
                var id = withSameName.get().getId();
                throw new ConflictingResourceException(id, "Genre with this name already exists");
            }

            genre.setName(updates.name);
        }

        return genre;
    }


    public void deleteGenre(long genreId) throws ResourceNotFoundException, DeletionOfExistingRelationshipException {
        var genre = genreRepository.findById(genreId)
                .orElseThrow(ResourceNotFoundException::new);
        

        if (!genre.getMovies().isEmpty()) {
            throw new DeletionOfExistingRelationshipException("movies");
        }

        
        genreRepository.deleteById(genreId);
    }
}
