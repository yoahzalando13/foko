package com.foko.backend.service;

import com.foko.backend.model.User;
import com.foko.backend.model.UserConnexion;
import com.foko.backend.repository.UserConnexionRepository;
import com.foko.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserConnexionRepository userConnexionRepository;

    @Autowired
    private UserRepository userRepository; // ✅ CORRIGÉ

    public User createUser(User user, String numero) {

    UserConnexion uc = userConnexionRepository
            .findByNumeroUser(numero)
            .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

    user.setUserConnexion(uc);

    return userRepository.save(user);
}
}