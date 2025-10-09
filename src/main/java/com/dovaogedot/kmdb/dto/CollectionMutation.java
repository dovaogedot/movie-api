package com.dovaogedot.kmdb.dto;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

@Getter
public class CollectionMutation {
    public enum Operation {
        @JsonProperty("add")
        ADD,

        @JsonProperty("remove")
        REMOVE,

        @JsonProperty("clear")
        CLEAR,

        @JsonProperty("xor")
        XOR
    }

    @JsonProperty("op")
    @NotNull
    private Operation operation;
    
    @NotNull
    private Set<@Positive Long> ids = new HashSet<>();
}