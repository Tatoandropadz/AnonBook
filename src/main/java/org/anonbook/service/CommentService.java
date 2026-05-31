package org.anonbook.service;

import org.anonbook.dto.CommentDto;
import org.anonbook.mapper.AppMapper;
import org.anonbook.model.Comment;
import org.anonbook.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {
    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public List<CommentDto> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostIdOrderByCreatedAtAsc(postId)
                .stream().map(AppMapper::toDto).collect(Collectors.toList());
    }

    public void createComment(CommentDto dto) {
        Comment comment = new Comment();
        comment.setPostId(dto.postId);
        comment.setContent(dto.content);
        commentRepository.save(comment);
    }
}