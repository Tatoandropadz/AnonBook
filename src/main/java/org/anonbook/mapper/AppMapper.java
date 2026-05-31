package org.anonbook.mapper;

import org.anonbook.dto.CommentDto;
import org.anonbook.dto.PostDto;
import org.anonbook.model.Comment;
import org.anonbook.model.Post;

public class AppMapper {
    public static PostDto toDto(Post post) {
        PostDto dto = new PostDto();
        dto.id = post.getId();
        dto.content = post.getContent();
        if (post.getImageName() != null) {
            dto.imageUrl = "/uploads/" + post.getImageName();
        }
        dto.createdAt = post.getCreatedAt();
        return dto;
    }

    public static CommentDto toDto(Comment comment) {
        CommentDto dto = new CommentDto();
        dto.id = comment.getId();
        dto.postId = comment.getPostId();
        dto.content = comment.getContent();
        dto.createdAt = comment.getCreatedAt();
        return dto;
    }
}