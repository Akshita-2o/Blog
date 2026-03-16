package com.akshitagupta.blog_rest_api.repository;

import com.akshitagupta.blog_rest_api.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

// https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostId(Long postId);
}

