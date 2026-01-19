package com.fitnessrpg.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;
    private String role;

    private int level;
    private int exp;
    private int expToNext;

    private int strength;
    private int agility;
    private int vitality;
    private int intelligence;

    private int streak;
    private LocalDate lastCompletedDate;
}
