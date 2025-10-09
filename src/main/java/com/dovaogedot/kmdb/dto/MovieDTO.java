package com.dovaogedot.kmdb.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class MovieDTO {
    @Getter
    @Setter
    public static class MovieGet {
        Long id;
        String title;
        Integer releaseYear;
        Integer duration;
        List<String> genres;
        List<String> actors;
    }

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

        List<@NotNull CollectionMutation> genres = new ArrayList<>();
        List<@NotNull CollectionMutation> actors = new ArrayList<>();

        public List<CollectionMutation> getGenreOperations() {
            return genres;
        }

        public List<CollectionMutation> getActorOperations() {
            return actors;
        }
    }
}
