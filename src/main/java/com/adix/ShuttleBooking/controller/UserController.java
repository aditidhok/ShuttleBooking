package com.adix.ShuttleBooking.controller;

import com.adix.ShuttleBooking.model.User;
import com.adix.ShuttleBooking.security.JwtService;
import com.adix.ShuttleBooking.server.IUserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private IUserService service;
    
    @Autowired
    private JwtService jwtService;
    
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private PasswordEncoder bcrypt;
//    BCryptPasswordEncoder bcrypt=new BCryptPasswordEncoder(12);

//    @GetMapping("/crf")
//    public CsrfToken getToken(HttpServletRequest req)
//    {
//        return (CsrfToken) req.getAttribute("_csrf");
//    }

//    @GetMapping("/sessionid")
//    public String sessionID(HttpServletRequest req)
//    {
//        return req.getSession().getId();
//    }


    @PostMapping("/register")
    public User register(@RequestBody User u){
        u.setPassword(bcrypt.encode(u.getPassword()));
        return service.createUser(u);
    }
    @PostMapping("/login")
    public String loginUser(@RequestBody User u){
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(u.getFirstName(), u.getPassword()));
        if(authentication.isAuthenticated()){
            String jwt= jwtService.generateToken(u.getFirstName());
            return jwt;
        }else return "invalid";
    }

    @GetMapping("/fetchUsers")
    public List<User> fetchUser(){
        return service.fetchUser();
    }




}
