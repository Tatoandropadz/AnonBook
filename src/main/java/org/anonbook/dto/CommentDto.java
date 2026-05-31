package org.anonbook.dto;

import java.time.LocalDateTime;

public class CommentDto {
    public Integer id;
    public Integer postId;
    public String content;
    public LocalDateTime createdAt;
}