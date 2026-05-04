package com.foko.backend.service;

import com.foko.backend.dto.LoginRequest;
import com.foko.backend.model.UserConnexion;

public interface AuthService {
    
    
    
    
    UserConnexion register(UserConnexion user);
    String login(LoginRequest request);
    
}