package com.paras.miniWallet.controller;


import com.paras.miniWallet.entity.User;
import com.paras.miniWallet.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController
{
    private final UserService userService;

    public UserController (UserService userService)
    {
         this.userService =  userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user)
    {
        return userService.createUser(user);
    }
}
