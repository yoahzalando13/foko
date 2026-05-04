package com.foko.backend.controller;
import java.util.Map;
import com.foko.backend.dto.LoginRequest;
import com.foko.backend.model.UserConnexion;
import com.foko.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.foko.backend.model.User;
import com.foko.backend.service.UserService;
import com.foko.backend.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseCookie;
import org.springframework.http.HttpHeaders;


@RestController
@RequestMapping("/auth")
@CrossOrigin("*") // pour React
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private UserService userService;
    @Autowired
    private JwtService jwtService;

    // 🔥 REGISTER API
    @PostMapping("/register")
    public UserConnexion register(@RequestBody UserConnexion user) {
        return authService.register(user);
    }

    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request) {

    String token = authService.login(request);
    System.err.println("Token generated: " + token); // Debug log
    return ResponseEntity.ok(Map.of("token", token));
}
    @PostMapping("/user")
public User createUser(@RequestBody User user, HttpServletRequest request) {

    String token = request.getHeader("Authorization").substring(7);
    String numero = jwtService.extractNumero(token);

    return userService.createUser(user, numero);
}
}