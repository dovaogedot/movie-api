package com.dovaogedot.kmdb.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;


/**
 * Base object for all entities. Defines primary key.
 */
@MappedSuperclass
public abstract class BaseEntity<ID> {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private ID id;


    public abstract void clearRelations();
}