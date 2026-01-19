package com.fitnessrpg.dto;

import lombok.Data;

import java.time.LocalDate;

public class response {

    @Data
    public static class AuthResponse {
        private String token;
        private String email;
    }

    @Data
    public static class UserProfileResponse {
        private String id;
        private String email;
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

    @Data
    public static class QuestResponse {
        private String id;
        private String name;
        private int expReward;
        private String statReward;
        private boolean completedToday;
    }

    @Data
    public static class ApiResponse<T> {
        private boolean success;
        private String message;
        private T data;

        public static <T> ApiResponse<T> success(T data) {
            ApiResponse<T> response = new ApiResponse<>();
            response.success = true;
            response.data = data;
            return response;
        }

        public static <T> ApiResponse<T> error(String message) {
            ApiResponse<T> response = new ApiResponse<>();
            response.success = false;
            response.message = message;
            return response;
        }
    }
}
