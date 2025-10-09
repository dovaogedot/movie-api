package com.dovaogedot.kmdb.mapping.fetcher;

import java.util.Set;
import java.util.stream.Collectors;

import com.dovaogedot.kmdb.repository.BaseRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class Fetcher<T> {
    private final BaseRepository<T> repository;

    public Set<T> fetch(Set<Long> ids) {
        return ids.stream()
                .map(repository::findByIdOrThrow)
                .collect(Collectors.toSet());
    }
}