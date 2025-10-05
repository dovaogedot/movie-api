package com.dovaogedot.kmdb.dto;

import com.dovaogedot.kmdb.dto.groups.Patch;
import com.dovaogedot.kmdb.dto.groups.Post;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Getter;


@Getter
public class GenreDTO {
    @Null(message = "Id must not be provided", groups = {Post.class, Patch.class})
    public Long id;

    @NotNull(groups = Post.class)
    @NotBlank
    public String name;
}
