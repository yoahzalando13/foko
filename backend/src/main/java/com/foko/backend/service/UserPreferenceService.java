package com.foko.backend.service;

import com.foko.backend.dto.UserPreferenceRequest;
import com.foko.backend.dto.UserPreferenceResponse;
import com.foko.backend.model.User;
import com.foko.backend.model.UserConnexion;
import com.foko.backend.model.UserPreference;
import com.foko.backend.repository.UserConnexionRepository;
import com.foko.backend.repository.UserPreferenceRepository;
import org.springframework.stereotype.Service;

@Service
public class UserPreferenceService {

    private final UserConnexionRepository userConnexionRepository;
    private final UserPreferenceRepository userPreferenceRepository;

    public UserPreferenceService(
            UserConnexionRepository userConnexionRepository,
            UserPreferenceRepository userPreferenceRepository
    ) {
        this.userConnexionRepository = userConnexionRepository;
        this.userPreferenceRepository = userPreferenceRepository;
    }

    public UserPreferenceResponse savePreference(String numero, UserPreferenceRequest request) {

        UserConnexion uc = userConnexionRepository.findByNumeroUser(numero)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        User user = uc.getUser();

        if (user == null) {
            throw new RuntimeException("Profil utilisateur non créé");
        }

        UserPreference preference = userPreferenceRepository.findById(user.getId())
                .orElse(new UserPreference());

        preference.setUser(user);
        preference.setAgePreference(request.getAgePreference());

        UserPreference savedPreference = userPreferenceRepository.save(preference);

        return new UserPreferenceResponse(
                savedPreference.getIdUser(),
                savedPreference.getAgePreference()
        );
    }
}