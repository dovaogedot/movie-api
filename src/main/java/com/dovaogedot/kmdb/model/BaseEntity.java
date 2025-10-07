package com.dovaogedot.kmdb.model;

import com.dovaogedot.kmdb.dto.groups.Patch;
import com.dovaogedot.kmdb.dto.groups.Post;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.Null;
import lombok.Getter;

/**
 * Base object for all entities. Defines primary key.
 */
@MappedSuperclass
public abstract class BaseEntity<ID> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    @Null(message = "Id must not be provided", groups = { Post.class, Patch.class })
    private ID id;

    //

    /**
     * Breaks all associations with other entities.
     */
    public abstract void clearRelations();
}