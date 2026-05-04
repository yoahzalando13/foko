package com.foko.backend.service;

import com.foko.backend.model.User;
import com.foko.backend.model.UserConnexion;
import com.foko.backend.model.UserDetail;
import com.foko.backend.repository.UserConnexionRepository;
import com.foko.backend.repository.UserRepository;
import com.foko.backend.repository.UserDetailRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class UserDetailService {

    @Autowired
    private UserConnexionRepository userConnexionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserDetailRepository userDetailRepository;

    public UserDetail createUserDetail(Authentication auth, UserDetail detail) {

        // 1. récupérer numéro depuis JWT
        String numero = auth.getName();

        // 2. trouver UserConnexion
        UserConnexion uc = userConnexionRepository
                .findByNumeroUser(numero)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        // 3. trouver User lié
        User user = userRepository
                .findByUserConnexion(uc)
                .orElseThrow(() -> new RuntimeException("User introuvable"));

        // 4. lier user detail
        detail.setUser(user);

        // 5. save
        return userDetailRepository.save(detail);
    }
}