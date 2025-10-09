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

public class ActorDTO {
    private static final String birthDateRegex = "^\\d{4}-\\d{2}-\\d{2}$";

    @Getter
    @Setter
    public static class ActorGet {
        public long id;
        public String name;
        public LocalDate birthDate;
        public List<String> movies;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class ActorCreate {
        @Null(message = "id must not be provided")
        public Long id;

        @NotBlank
        public String name;

        @NotNull
        @Pattern(regexp = birthDateRegex, message = "must be in YYYY-MM-DD format")
        public String birthDate;

        public ActorCreate(String name, String birthDate) {
            this.name = name;
            this.birthDate = birthDate;
        }
    }

    public static class ActorUpdate {
        @Null(message = "id must not be provided")
        public Long id;

        @Pattern(regexp = "^.*\\S.*$", message = "must contain at least one non-whitespace character")
        public String name;

        @Pattern(regexp = birthDateRegex, message = "must be in YYYY-MM-DD format")
        public String birthDate;
    }
}
