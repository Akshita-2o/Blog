package com.akshitagupta.blog_rest_api.repository;

import com.akshitagupta.blog_rest_api.entity.Role;
import com.akshitagupta.blog_rest_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    Optional<User>findByEmail(String email);
    Optional<User>findByUsernameOrEmail(String username, String email);

}
