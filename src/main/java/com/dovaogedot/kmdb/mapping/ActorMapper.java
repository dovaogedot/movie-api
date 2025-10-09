package com.dovaogedot.kmdb.mapping;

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
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Movie;

@Mapper(componentModel = "spring")
public interface ActorMapper {

    @Mapping(target = "movies", ignore = true)
    Actor fromDto(ActorCreate dto);

    default LocalDate stringToLocalDate(String dateStr) throws InvalidPropertyException {
        try {
            return LocalDate.parse(dateStr);
        } catch (Exception ex) {
            throw new InvalidPropertyException("birthDate", "must be a valid date");
        }
    }

    ActorGet toDto(Actor entity);

    default String movieToString(Movie movie) {
        return movie.getTitle();
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "movies", ignore = true)
    Actor update(@MappingTarget Actor target, ActorUpdate source);

}
