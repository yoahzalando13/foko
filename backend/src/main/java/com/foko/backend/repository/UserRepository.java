package com.foko.backend.repository;

import com.foko.backend.model.User;
import com.foko.backend.model.UserConnexion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserConnexion(UserConnexion userConnexion);
    List<User> findByAgeUserAndIdNot(int ageUser, Long id);
     @Query("""
        SELECT u
        FROM User u
        WHERE u.id <> :currentUserId
        ORDER BY ABS(u.ageUser - :agePreference) ASC
    """)
    List<User> findRecommendedUsersByAgePreference(
            @Param("agePreference") int agePreference,
            @Param("currentUserId") Long currentUserId
    );
}