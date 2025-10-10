package com.dovaogedot.kmdb.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTOs for {@link Movie}.
 */
public class MovieDTO {

    /**
     * DTO for presenting {@link Movie} objects.
     */
    @Setter
    @Getter
    public static class MovieGet {
        Long id;
        String title;
        Integer releaseYear;
        Integer duration;
        List<String> genres;
        List<String> actors;
    }

    /**
     * DTO for creating {@link Movie} objects.
     */
    @Getter
    @NoArgsConstructor
    public static class MovieCreate {
        @Null(message = "id must not be provided")
        Long id;

        @NotNull
        @Pattern(regexp = "^.*\\S.*$", message = "must contain at least one non-whitespace character")
        String title;

        @NotNull
        @Positive
        int releaseYear;

        @NotNull
        @Positive
        int duration;

        @NotNull
        Set<@Positive Long> genres;

        @NotNull
        Set<@Positive Long> actors;

        public MovieCreate(String title,
                int releaseYear,
                int duration,
                Set<Long> genres,
                Set<Long> actors) {
            this.title = title;
            this.releaseYear = releaseYear;
            this.duration = duration;
            this.genres = genres;
            this.actors = actors;
        }
    }

    /**
     * DTO for updating {@link Movie} objects.
     */
    @Getter
    public static class MovieUpdate {
        @Null(message = "id must not be provided")
        Long id;

        @Pattern(regexp = "^.*\\S.*$", message = "must contain at least one non-whitespace character")
        String title;

        @Positive
        Integer releaseYear;

        @Positive
        Integer duration;

        @JsonProperty("genres")
        List<@NotNull CollectionMutation> genreMutations = new ArrayList<>();

        @JsonProperty("actors")
        List<@NotNull CollectionMutation> actorMutations = new ArrayList<>();
    }
    
}
