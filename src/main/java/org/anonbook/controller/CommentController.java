package org.anonbook.controller;

import org.anonbook.dto.CommentDto;
import org.anonbook.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping("/{postId}")
    public List<CommentDto> getByPostId(@PathVariable Long postId) {
        return commentService.getCommentsByPostId(postId);
    }

    @PostMapping
    public void create(@RequestBody CommentDto commentDto) {
        commentService.createComment(commentDto);
    }
}