package com.dovaogedot.kmdb.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTOs for {@link Genre}.
 */
public class GenreDTO {

    /**
     * DTO for presenting {@link Genre} objects.
     */
    @Getter
    @Setter
    public static class GenreGet {
        long id;
        String name;
        List<String> movies;
    }

    /**
     * DTO for creating {@link Genre} objects.
     */
    @Getter
    @Setter
    @NoArgsConstructor
    public static class GenreCreate {
        @Null(message = "id must not be provided")
        Long id;

        @NotBlank
        String name;

        public GenreCreate(String name) {
            this.name = name;
        }
    }

    /**
     * DTO for updating {@link Genre} objects.
     */
    public static class GenreUpdate {
        @Null(message = "id must not be provided")
        Long id;
        
        @Pattern(regexp = "^.*\\S.*$", message = "must contain at least one non-whitespace character")
        String name;
    }

}
