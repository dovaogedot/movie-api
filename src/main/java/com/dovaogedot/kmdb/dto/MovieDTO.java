package com.dovaogedot.kmdb.dto;

import com.dovaogedot.kmdb.dto.groups.Patch;
import com.dovaogedot.kmdb.dto.groups.Post;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Positive;
import lombok.Getter;


@Getter
public class MovieDTO {
    @Null(message = "Id must not be provided", groups = {Post.class, Patch.class})
    public Long id;

    @NotNull(groups = Post.class)
    @NotBlank
    public String title;

    @NotNull(groups = Post.class)
    @Positive
    public Integer releaseYear;

    @NotNull(groups = Post.class)
    @Positive
    public Integer duration;
}