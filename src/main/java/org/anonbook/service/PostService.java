package org.anonbook.service;

import org.anonbook.dto.PostDto;
import org.anonbook.mapper.AppMapper;
import org.anonbook.model.Post;
import org.anonbook.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PostService {
    private final PostRepository postRepository;
    private final String UPLOAD_DIR = "uploads/";

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<PostDto> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(AppMapper::toDto).collect(Collectors.toList());
    }

    public PostDto getPostById(Long id) {
        return postRepository.findById(id).map(AppMapper::toDto).orElse(null);
    }

    public PostDto createPost(String content, MultipartFile file) throws IOException {
        Post post = new Post();
        post.setContent(content);

        if (file != null && !file.isEmpty()) {
            // Ensure uploads directory exists
            Files.createDirectories(Paths.get(UPLOAD_DIR));
            // Create a unique filename
            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR + fileName);
            Files.write(filePath, file.getBytes());

            post.setImageName(fileName);
        }

        Post savedPost = postRepository.save(post);
        return AppMapper.toDto(savedPost);
    }
}