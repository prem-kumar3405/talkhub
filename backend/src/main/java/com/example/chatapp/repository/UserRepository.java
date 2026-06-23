package com.example.chatapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.chatapp.model.User;

import java.util.List;
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);

    User findByEmailAndPassword(String email, String password);

    User findByEmail(String email);
    List<User> findByUsernameContains(String username);

}