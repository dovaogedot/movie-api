package com.dovaogedot.kmdb.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class MoviePayload {
    
    @NotEmpty
    public String title;

    @NotNull
    @Positive
    public Integer releaseYear;

    @NotNull
    @Positive
    public Integer duration;

}