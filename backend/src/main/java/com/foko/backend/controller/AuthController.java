package com.foko.backend.controller;

import java.util.Map;

import com.foko.backend.dto.LoginRequest;
import com.foko.backend.model.User;
import com.foko.backend.model.UserConnexion;
import com.foko.backend.model.UserDetail;
import com.foko.backend.service.AuthService;
import com.foko.backend.service.UserService;
import com.foko.backend.service.UserDetailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @Autowired
    private UserDetailService userDetailService;

    // 🔥 REGISTER
    @PostMapping("/register")
    public UserConnexion register(@RequestBody UserConnexion user) {
        return authService.register(user);
    }

    // 🔥 LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        String token = authService.login(request);
        return ResponseEntity.ok(Map.of("token", token));
    }

    // 🔥 CREATE USER (profil)
    @PostMapping("/user")
    public User createUser(@RequestBody User user, Authentication auth) {

        String numero = auth.getName();
        return userService.createUser(user, numero);
    }

    // 🔥 CREATE USER DETAIL (CE QUE TU VEUX)
        @PostMapping("/user-detail")
        public UserDetail createUserDetail(Authentication auth,
                                        @RequestBody UserDetail detail) {
            return userDetailService.createUserDetail(auth, detail);
        }
}