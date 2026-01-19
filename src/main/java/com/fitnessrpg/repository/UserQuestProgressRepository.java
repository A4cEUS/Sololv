package com.fitnessrpg.repository;

import com.fitnessrpg.entity.Quest;
import com.fitnessrpg.entity.User;
import com.fitnessrpg.entity.UserQuestProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserQuestProgressRepository extends JpaRepository<UserQuestProgress, UUID> {

    boolean existsByUserAndQuestAndCompletedDate(User user, Quest quest, LocalDate date);

    long countByUserAndCompletedDate(User user, LocalDate date);

    List<UserQuestProgress> findByUserAndCompletedDate(User user, LocalDate date);

    @Query("SELECT uqp FROM UserQuestProgress uqp WHERE uqp.user = :user AND uqp.completedDate = :date")
    List<UserQuestProgress> findTodayCompletedQuests(@Param("user") User user, @Param("date") LocalDate date);

    Optional<UserQuestProgress> findByUserAndQuestAndCompletedDate(User user, Quest quest, LocalDate date);
}
