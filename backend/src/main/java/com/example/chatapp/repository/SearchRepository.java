package com.example.chatapp.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.chatapp.model.User;
import java.util.List;

public interface SearchRepository extends JpaRepository<User,Long>{

    List<User> findByUsernameContains(String username);
}
