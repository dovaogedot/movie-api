package com.dovaogedot.kmdb.dto;

import java.util.Date;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class ActorPayload {
    @NotEmpty
    public String name;

    @NotNull
    public Date birthDate;
}