package com.fitnessrpg.service;

import com.fitnessrpg.dto.response;
import com.fitnessrpg.entity.Quest;
import com.fitnessrpg.entity.User;
import com.fitnessrpg.entity.UserQuestProgress;
import com.fitnessrpg.exception.ApiException;
import com.fitnessrpg.repository.QuestRepository;
import com.fitnessrpg.repository.UserQuestProgressRepository;
import com.fitnessrpg.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class QuestService {

    private final QuestRepository questRepository;
    private final UserQuestProgressRepository userQuestProgressRepository;
    private final UserService userService;
    private final UserRepository userRepository;

    public List<response.QuestResponse> getAllQuests() {
        User currentUser = userService.getCurrentUser();
        LocalDate today = LocalDate.now();

        // Debug: Check quest count
        long questCount = questRepository.count();
        log.debug("Total quests in database: {}", questCount);
        
        List<Quest> allQuests = questRepository.findAll();
        log.debug("Quests retrieved from repository: {}", allQuests.size());
        
        if (allQuests.isEmpty()) {
            log.warn("No quests found in database! Quest count: {}", questCount);
        } else {
            log.debug("First quest: {}", allQuests.get(0).getName());
        }
        
        List<UserQuestProgress> todayCompleted = userQuestProgressRepository
                .findByUserAndCompletedDate(currentUser, today);

        return allQuests.stream()
                .map(quest -> {
                    response.QuestResponse questResponse = new response.QuestResponse();
                    questResponse.setId(quest.getId().toString());
                    questResponse.setName(quest.getName());
                    questResponse.setExpReward(quest.getExpReward());
                    questResponse.setStatReward(quest.getStatReward());

                    boolean completedToday = todayCompleted.stream()
                            .anyMatch(progress -> progress.getQuest().getId().equals(quest.getId()));
                    questResponse.setCompletedToday(completedToday);

                    return questResponse;
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public response.QuestResponse completeQuest(UUID questId) {
        User user = userService.getCurrentUser();
        LocalDate today = LocalDate.now();

        Quest quest = questRepository.findById(questId)
                .orElseThrow(() -> new ApiException("Quest not found", HttpStatus.NOT_FOUND));

        // Check if already completed today
        if (userQuestProgressRepository.existsByUserAndQuestAndCompletedDate(user, quest, today)) {
            throw new ApiException("Quest already completed today", HttpStatus.CONFLICT);
        }

        // Create progress record
        UserQuestProgress progress = new UserQuestProgress();
        progress.setUser(user);
        progress.setQuest(quest);
        progress.setCompletedDate(today);
        userQuestProgressRepository.save(progress);

        // Grant rewards
        userService.addExp(user, quest.getExpReward());
        userService.increaseStat(user, quest.getStatReward(), 1);

        // Update streak logic
        updateStreak(user, today);
        userRepository.save(user);

        // Reload user to get updated stats
        user = userService.getCurrentUser();

        // Build response
        response.QuestResponse questResponse = new response.QuestResponse();
        questResponse.setId(quest.getId().toString());
        questResponse.setName(quest.getName());
        questResponse.setExpReward(quest.getExpReward());
        questResponse.setStatReward(quest.getStatReward());
        questResponse.setCompletedToday(true);

        return questResponse;
    }

    @Transactional
    public void updateStreak(User user, LocalDate completionDate) {
        LocalDate lastCompletedDate = user.getLastCompletedDate();
        LocalDate yesterday = completionDate.minusDays(1);

        // Check if all quests are completed today
        long totalQuests = questRepository.count();
        long completedToday = userQuestProgressRepository.countByUserAndCompletedDate(user, completionDate);

        if (completedToday < totalQuests) {
            // Not all quests completed, don't update streak yet
            return;
        }

        // All quests completed today - update streak
        if (lastCompletedDate == null) {
            // First time completing all quests
            user.setStreak(1);
            user.setLastCompletedDate(completionDate);
        } else if (lastCompletedDate.equals(yesterday)) {
            // Consecutive day - increment streak
            user.setStreak(user.getStreak() + 1);
            user.setLastCompletedDate(completionDate);
        } else if (lastCompletedDate.equals(completionDate)) {
            // Already updated today, don't change
            // This handles the case where multiple quests are completed in the same transaction
        } else {
            // Streak broken - reset to 1
            user.setStreak(1);
            user.setLastCompletedDate(completionDate);
        }
    }
}
