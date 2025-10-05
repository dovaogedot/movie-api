package com.dovaogedot.kmdb.dto;

import java.time.LocalDate;

import com.dovaogedot.kmdb.dto.groups.Patch;
import com.dovaogedot.kmdb.dto.groups.Post;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Getter;


@Getter
public class ActorDTO {
    @Null(message = "Id must not be provided", groups = {Post.class, Patch.class})
    public Long id;

    @NotNull(groups = Post.class)
    @NotBlank
    public String name;

    @NotNull(groups = Post.class)
    public LocalDate birthDate;
}