package com.dovaogedot.kmdb.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;


public class ActorPayload {

    @NotEmpty
    public String name;

    @NotNull
    public LocalDate birthDate;
    
}