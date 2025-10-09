package com.dovaogedot.kmdb.mapping;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreUpdate;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;

@Mapper(componentModel = "spring")
public interface GenreMapper {
    
    @Mapping(target = "movies", ignore = true)
    Genre fromDto(GenreCreate dto);

    GenreGet toDto(Genre entity);

    default String movieToString(Movie movie) {
        return movie.getTitle();
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "movies", ignore = true)
    Genre update(@MappingTarget Genre target, GenreUpdate source);
}
