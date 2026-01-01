package com.user.controller;

import com.user.model.User;
import com.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    RestTemplate restTemplate;

    @GetMapping("/{userid}")
    public User getUser(@PathVariable Long userid){
        User user =  userService.getUser(userid);
        List contacts = restTemplate.getForObject("http://ContactService/contact/user/"+userid, List.class);
        user.setContacts(contacts);
        return user;
    }
}
