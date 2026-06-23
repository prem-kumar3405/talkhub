package com.example.chatapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.chatapp.service.SearchService;
import com.example.chatapp.model.User;


@RestController
public class SearchController {


    @Autowired
    SearchService searchService;
   
    @GetMapping("/search")
    public List<User> seaUsers(@RequestParam String username){
        return searchService.searchUsersByUsername(username);
    }
}
