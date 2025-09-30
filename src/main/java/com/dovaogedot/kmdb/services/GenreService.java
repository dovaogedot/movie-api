package com.dovaogedot.kmdb.services;

import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.repositories.GenreRepository;

import com.dovaogedot.kmdb.mapping.GenreMapper;
import com.dovaogedot.kmdb.exceptions.ConflictingResourceException;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.model.Genre;

/**
 * Service for managing {@link Genre} entities
 */
@Service
public class GenreService extends KmdbService<Genre, GenreRepository, GenreMapper> {

    public GenreService(GenreRepository repository, GenreMapper mapper) {
        super(repository, mapper);
    }

    /**
     * Saves genre
     * 
     * @param genre genre to save
     * @return saved genre
     * 
     * @throws ConflictingResourceException if genre with same name already exists
     */
    @Override
    public Genre create(Genre genre) {
        var conflictingEntity = repository.findByName(genre.getName());

        if (conflictingEntity.isPresent()) {
            var id = conflictingEntity.get().getId();
            throw new ConflictingResourceException(id, "Genre with this name already exists");
        }

        return super.create(genre);
    }

    /**
     * Updates genre with given id
     * 
     * @param genreId id of the genre to update
     * @param updates genre with desired updates
     * @return updated genre
     * 
     * @throws ConflictingResourceException if genre with updated name already exists
     */
    @Override
    public Genre updateById(long genreId, Genre updates) {
        var genre = repository.findById(genreId)
                .orElseThrow(ResourceNotFoundException::new);

        if (updates.getName() != null) {
            repository.findByName(updates.getName())
                    .map(Genre::getId)
                    .ifPresent(id -> {
                        throw new ConflictingResourceException(id, "Genre with this name already exists");
                    });
        }

        return super.update(genre, updates);
    }

}
