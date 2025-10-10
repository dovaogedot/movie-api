package com.dovaogedot.kmdb.dto;

import java.time.LocalDate;
import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTOs for {@link Actor}.
 */
public class ActorDTO {

    private static final String birthDateRegex = "^\\d{4}-\\d{2}-\\d{2}$";

    /**
     * DTO for presenting {@link Actor} objects.
     */
    @Getter
    @Setter
    public static class ActorGet {
        long id;
        String name;
        LocalDate birthDate;
        List<String> movies;
    }

    /**
     * DTO for creating {@link Actor} objects.
     */
    @Getter
    @Setter
    @NoArgsConstructor
    public static class ActorCreate {
        @Null(message = "id must not be provided")
        Long id;

        @NotBlank
        String name;

        @NotNull
        @Pattern(regexp = birthDateRegex, message = "must be in YYYY-MM-DD format")
        String birthDate;

        public ActorCreate(String name, String birthDate) {
            this.name = name;
            this.birthDate = birthDate;
        }
    }

    /**
     * DTO for updating {@link Actor} objects.
     */
    public static class ActorUpdate {
        @Null(message = "id must not be provided")
        Long id;

        @Pattern(regexp = "^.*\\S.*$", message = "must contain at least one non-whitespace character")
        String name;

        @Pattern(regexp = birthDateRegex, message = "must be in YYYY-MM-DD format")
        String birthDate;
    }

}
