package com.dovaogedot.kmdb.dto;

import jakarta.validation.constraints.NotEmpty;


public class GenrePayload {

    @NotEmpty
    public String name;
    
}
