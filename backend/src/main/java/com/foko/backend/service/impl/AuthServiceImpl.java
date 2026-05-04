package com.foko.backend.service.impl;

import com.foko.backend.dto.LoginRequest;
import com.foko.backend.model.UserConnexion;
import com.foko.backend.repository.UserConnexionRepository;
import com.foko.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.foko.backend.security.JwtService;


@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserConnexionRepository repo;

    @Autowired
    private JwtService jwtService;

    @Override
    public UserConnexion register(UserConnexion user) {

        // Vérifier si numéro existe déjà
        if (repo.findByNumeroUser(user.getNumeroUser()).isPresent()) {
            throw new RuntimeException("Numéro déjà utilisé !");
        }

        return repo.save(user);
    }

    @Override
    public String login(LoginRequest request) {

    UserConnexion user = repo.findByNumeroUser(request.getNumeroUser())
        .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

    if (!user.getMdpUser().equals(request.getMdpUser())) {
        throw new RuntimeException("Mot de passe incorrect");
    }

    // 🔐 Générer JWT
    return jwtService.generateToken(user.getNumeroUser());
}
}