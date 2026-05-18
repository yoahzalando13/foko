package com.foko.backend.service;
import com.foko.backend.dto.UserPublicResponse;
import com.foko.backend.dto.CurrentUserResponse;
import com.foko.backend.model.User;
import com.foko.backend.model.UserConnexion;
import com.foko.backend.model.UserPreference;
import com.foko.backend.repository.UserConnexionRepository;
import com.foko.backend.repository.UserPreferenceRepository;
import com.foko.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserConnexionRepository userConnexionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserPreferenceRepository userPreferenceRepository;

    public User createUser(User user, String numero) {

        UserConnexion uc = userConnexionRepository
                .findByNumeroUser(numero)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        // Empêche de recréer un profil pour le même compte
        if (uc.getUser() != null) {
            throw new RuntimeException("Le profil utilisateur existe déjà");
        }

        user.setUserConnexion(uc);

        return userRepository.save(user);
    }

    public CurrentUserResponse getCurrentUser(String numero) {

        UserConnexion uc = userConnexionRepository
                .findByNumeroUser(numero)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        User user = uc.getUser();

        if (user == null) {
            throw new RuntimeException("Profil utilisateur non créé");
        }

        return new CurrentUserResponse(
                user.getId(),
                uc.getNumeroUser(),
                user.getNomUser(),
                user.getPrenomUser(),
                user.getAgeUser()
        );
    }

    public List<UserPublicResponse> getAllUsers() {
    return userRepository.findAll()
            .stream()
            .map(user -> new UserPublicResponse(
                    user.getId(),
                    user.getNomUser(),
                    user.getPrenomUser(),
                    user.getAgeUser(),
                    user.getEtatUser().getLibelleEtatUser()
            ))
            .toList();
    }

    public List<UserPublicResponse> getUsersByMyPreference(String numero) {

    UserConnexion uc = userConnexionRepository.findByNumeroUser(numero)
            .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

    User currentUser = uc.getUser();

    if (currentUser == null) {
        throw new RuntimeException("Profil utilisateur non créé");
    }

    UserPreference preference = userPreferenceRepository.findById(currentUser.getId())
            .orElseThrow(() -> new RuntimeException("Préférence utilisateur non créée"));

    int agePreference = preference.getAgePreference();

    return userRepository.findByAgeUserAndIdNot(agePreference, currentUser.getId())
            .stream()
            .map(user -> new UserPublicResponse(
                    user.getId(),
                    user.getNomUser(),
                    user.getPrenomUser(),
                    user.getAgeUser(),
                    user.getEtatUser().getLibelleEtatUser()
            ))
            .toList();
    }

    public List<UserPublicResponse> getRecommendedUsers(String numero) {

    UserConnexion uc = userConnexionRepository.findByNumeroUser(numero)
            .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

    User currentUser = uc.getUser();

    if (currentUser == null) {
        throw new RuntimeException("Profil utilisateur non créé");
    }

    UserPreference preference = userPreferenceRepository.findById(currentUser.getId())
            .orElseThrow(() -> new RuntimeException("Préférence utilisateur non créée"));

    int agePreference = preference.getAgePreference();

    return userRepository.findRecommendedUsersByAgePreference(agePreference, currentUser.getId())
            .stream()
            .map(user -> new UserPublicResponse(
                    user.getId(),
                    user.getNomUser(),
                    user.getPrenomUser(),
                    user.getAgeUser(),
                    user.getEtatUser().getLibelleEtatUser()
            ))
            .toList();
    }
}