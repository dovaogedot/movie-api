package com.dovaogedot.kmdb.services.base.impl;

import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.repositories.GenreRepository;
import com.dovaogedot.kmdb.services.base.GenreService;
import com.dovaogedot.kmdb.exceptions.ConflictingResourceException;
import com.dovaogedot.kmdb.mapping.impl.GenreMapperImpl;
import com.dovaogedot.kmdb.model.Genre;


/**
 * Service for managing {@link Genre} entities
 */
@Service
public class GenreServiceImpl extends BaseServiceImpl<Genre, Long> implements GenreService {

    private final GenreRepository repository;

    public GenreServiceImpl(GenreRepository repository, GenreMapperImpl mapper) {
        super(repository, mapper);
        this.repository = repository;
    }

    /**
     * @throws ConflictingResourceException if genre with same name already exists
     */
    @Override
    public Genre save(Genre genre) {
        var conflictingEntity = repository.findByName(genre.getName());

        if (conflictingEntity.isPresent()) {
            var id = conflictingEntity.get().getId();
            throw new ConflictingResourceException(id, "Genre with this name already exists");
        }

        return super.save(genre);
    }

    /**
     * @throws ConflictingResourceException if genre with updated name already exists
     */
    @Override
    public Genre updateById(Long genreId, Genre updates) {
        var genre = getById(genreId);

        if (updates.getName() != null) {
            repository.findByName(updates.getName())
                    .map(Genre::getId)
                    .map(id -> {
                        throw new ConflictingResourceException(id, "Genre with this name already exists");
                    });
        }

        return super.update(genre, updates);
    }

}
