package com.dovaogedot.kmdb.exceptions;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * Unable to delete entity due to it having relationship with one or more
 * entities.
 */
public class RelationExistsException extends RuntimeException {

    private RelationExistsException(String message) {
        super(message);
    }

    /**
     * Constructs exception message based on entity name and number of relations.
     * 
     * @param thisResourceName name describing entity
     * @param relationsCount   existing relations and their count
     */
    public RelationExistsException(String thisResourceName, Map<String, Integer> relationsCount) {
        this("Cannot delete " + thisResourceName + " because it has "
                + relationsCount.entrySet().stream()
                        .map(e -> "" + e.getValue() + " associated " + e.getKey())
                        .collect(Collectors.joining(" and "))
                + ".");
    }

    public RelationExistsException() {
        this("Cannot delete the resource because it has existing relationship with another resource");
    }

}
