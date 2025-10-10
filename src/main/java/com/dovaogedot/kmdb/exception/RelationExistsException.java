package com.dovaogedot.kmdb.exception;

import java.util.Map;
import java.util.stream.Collectors;

import lombok.Getter;

/**
 * Unable to delete entity due to it having relationship with one or more
 * entities.
 */
@Getter
public class RelationExistsException extends RuntimeException {

    /**
     * Name describing resource.
     */
    final String resourceName;

    /**
     * Existing relations and their count.
     */
    final Map<String, Integer> resourceRelations;

    /**
     * @param resourceName      name describing entity
     * @param resourceRelations existing relations and their count
     */
    public RelationExistsException(String resourceName, Map<String, Integer> resourceRelations) {
        super("Cannot delete " + resourceName + " because it has "
                + resourceRelations.entrySet().stream()
                        .map(e -> "" + e.getValue() + " associated " + e.getKey())
                        .collect(Collectors.joining(" and "))
                + ".");

        this.resourceName = resourceName;
        this.resourceRelations = resourceRelations;
    }

}
