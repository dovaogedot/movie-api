package com.dovaogedot.kmdb.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class GenreDTO {
    @Getter
    @Setter
    public static class GenreGet {
        public long id;
        public String name;
        public List<String> movies;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class GenreCreate {
        @Null(message = "id must not be provided")
        public Long id;

        @NotBlank
        public String name;

        public GenreCreate(String name) {
            this.name = name;
        }
    }

    public static class GenreUpdate {
        @Null(message = "id must not be provided")
        public Long id;
        
        @Pattern(regexp = "^.*\\S.*$", message = "must contain at least one non-whitespace character")
        public String name;
    }
}
