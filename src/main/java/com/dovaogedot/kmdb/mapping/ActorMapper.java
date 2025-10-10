package com.dovaogedot.kmdb.mapping;

import com.dovaogedot.kmdb.dto.ActorDTO.ActorCreate;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorUpdate;
import com.dovaogedot.kmdb.model.Actor;

/**
 * Mapper of {@link Actor} entities.
 */
public interface ActorMapper extends BaseMapper<Actor, ActorCreate, ActorGet, ActorUpdate> {
}
