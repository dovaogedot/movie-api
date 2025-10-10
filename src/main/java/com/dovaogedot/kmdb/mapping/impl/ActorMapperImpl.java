package com.dovaogedot.kmdb.mapping.impl;

import java.time.LocalDate;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.dovaogedot.kmdb.dto.ActorDTO.ActorCreate;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorUpdate;
import com.dovaogedot.kmdb.exception.InvalidPropertyException;
import com.dovaogedot.kmdb.mapping.ActorMapper;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Movie;

/**
 * MapStruct implementation of {@link ActorMapper}.
 */
@Mapper(componentModel = "spring")
public abstract class ActorMapperImpl implements ActorMapper {

    @Override
    @Mapping(target = "movies", ignore = true)
    public abstract Actor fromDto(ActorCreate dto);

    @Override
    public abstract ActorGet toDto(Actor entity);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "movies", ignore = true)
    public abstract Actor update(@MappingTarget Actor target, ActorUpdate source);

    protected LocalDate stringToLocalDate(String dateStr) throws InvalidPropertyException {
        try {
            return LocalDate.parse(dateStr);
        } catch (Exception ex) {
            throw new InvalidPropertyException("birthDate", "must be a valid date");
        }
    }

    protected String movieToString(Movie movie) {
        return movie.getTitle();
    }

}
