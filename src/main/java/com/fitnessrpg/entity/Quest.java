package com.fitnessrpg.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "quests")
@Getter
@Setter
public class Quest {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(name = "exp_reward", nullable = false)
    private int expReward;

    @Column(name = "stat_reward", nullable = false)
    private String statReward; // "strength", "agility", "vitality", "intelligence"
}

