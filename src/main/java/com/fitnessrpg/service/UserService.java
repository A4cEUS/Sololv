package com.fitnessrpg.service;

import com.fitnessrpg.dto.response;
import com.fitnessrpg.entity.User;
import com.fitnessrpg.exception.ApiException;
import com.fitnessrpg.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ApiException("User not found", HttpStatus.NOT_FOUND));
    }

    public response.UserProfileResponse getProfile() {
        User user = getCurrentUser();
        return mapToUserProfileResponse(user);
    }

    @Transactional
    public void addExp(User user, int expAmount) {
        user.setExp(user.getExp() + expAmount);
        processLevelUp(user);
        userRepository.save(user);
    }

    @Transactional
    public void processLevelUp(User user) {
        while (user.getExp() >= user.getExpToNext()) {
            user.setExp(user.getExp() - user.getExpToNext());
            user.setLevel(user.getLevel() + 1);

            // Recalculate expToNext for new level
            user.setExpToNext(user.getLevel() * 100);

            // Auto-increase stats on level-up
            user.setStrength(user.getStrength() + 1);
            user.setAgility(user.getAgility() + 1);
            user.setVitality(user.getVitality() + 1);
        }
    }

    @Transactional
    public void increaseStat(User user, String statName, int amount) {
        switch (statName.toLowerCase()) {
            case "strength" -> user.setStrength(user.getStrength() + amount);
            case "agility" -> user.setAgility(user.getAgility() + amount);
            case "vitality" -> user.setVitality(user.getVitality() + amount);
            case "intelligence" -> user.setIntelligence(user.getIntelligence() + amount);
            default -> throw new ApiException("Invalid stat name: " + statName, HttpStatus.BAD_REQUEST);
        }
        userRepository.save(user);
    }

    private response.UserProfileResponse mapToUserProfileResponse(User user) {
        response.UserProfileResponse response = new response.UserProfileResponse();
        response.setId(user.getId().toString());
        response.setEmail(user.getEmail());
        response.setLevel(user.getLevel());
        response.setExp(user.getExp());
        response.setExpToNext(user.getExpToNext());
        response.setStrength(user.getStrength());
        response.setAgility(user.getAgility());
        response.setVitality(user.getVitality());
        response.setIntelligence(user.getIntelligence());
        response.setStreak(user.getStreak());
        response.setLastCompletedDate(user.getLastCompletedDate());
        return response;
    }
}
