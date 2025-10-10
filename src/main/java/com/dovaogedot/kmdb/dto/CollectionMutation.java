package com.dovaogedot.kmdb.dto;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

/**
 * Represents a mutation to be applied to a collection of items.
 */
@Getter
public class CollectionMutation {

    /**
     * Supported mutation operations.
     */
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
    Operation operation;
    
    @NotNull
    Set<@Positive Long> ids = new HashSet<>();

}