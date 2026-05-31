package org.anonbook.controller;

import org.anonbook.dto.PostDto;
import org.anonbook.service.PostService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public List<PostDto> getAll() {
        return postService.getAllPosts();
    }

    @GetMapping("/{id}")
    public PostDto getById(@PathVariable Long id) {
        return postService.getPostById(id);
    }

    @PostMapping
    public PostDto create(@RequestParam("content") String content,
                          @RequestParam(value = "image", required = false) MultipartFile image) throws IOException {
        return postService.createPost(content, image);
    }
}