package com.example.chatapp.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.chatapp.repository.SearchRepository;
import com.example.chatapp.model.User;
import java.util.List;

@Service
public class SearchService {

    @Autowired
    SearchRepository searchRepo;
     
     public List<User> searchUsersByUsername(String username){
        return searchRepo.findByUsernameContains(username);
     }
}
