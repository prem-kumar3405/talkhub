package com.example.chatapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.chatapp.repository.UserRepository;
import com.example.chatapp.model.User;


@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserRepository userrepository;
  
     
    @PostMapping("/register")
    public Object registeruser(@RequestBody User user)
    {

        if(userrepository.findByEmail(user.getEmail())!=null)
        {
            return "email Already exists";
        }
        return userrepository.save(user);
    }

    @PostMapping("/login")
    public User loginUser(@RequestBody User user){

        User existingUser =
        userrepository.findByEmailAndPassword(
            user.getEmail(),
            user.getPassword()
        );

     return existingUser;
   } 

}
