package com.example.chatapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import com.example.chatapp.model.Contact;
import com.example.chatapp.model.User;

@Repository
public interface ContactRepository extends JpaRepository<Contact,Long>{

    List<Contact> findByUser(User user);
    boolean existsByUserAndContact(User user, User contact);
    
}
