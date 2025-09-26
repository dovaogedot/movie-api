package com.dovaogedot.kmdb.dto;

import jakarta.validation.constraints.NotEmpty;

public class GenreDto {
    @NotEmpty
    public String name;
}
