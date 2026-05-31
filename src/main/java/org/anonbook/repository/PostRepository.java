package org.anonbook.repository;

import org.anonbook.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
    java.util.List<Post> findAllByOrderByCreatedAtDesc();
}