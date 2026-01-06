package com.blogapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {
    private Long id;

    @NotBlank(message = "Comment body is mandatory")
    private String body;

    private String authorName;

    @NotNull(message = "Post ID is mandatory")
    private Long postId;
}