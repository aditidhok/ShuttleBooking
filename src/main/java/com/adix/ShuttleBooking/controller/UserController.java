package com.adix.ShuttleBooking.controller;

import com.adix.ShuttleBooking.model.User;
import com.adix.ShuttleBooking.server.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private IUserService service;

    @PostMapping("/createUser")
    public User createUser(@RequestBody User u){
        return service.createUser(u);
    }


}
