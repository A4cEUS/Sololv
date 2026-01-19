package com.fitnessrpg.repository;

import com.fitnessrpg.entity.Quest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QuestRepository extends JpaRepository<Quest, UUID> {}

