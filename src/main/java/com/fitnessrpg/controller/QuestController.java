package com.fitnessrpg.controller;

import com.fitnessrpg.dto.request;
import com.fitnessrpg.dto.response;
import com.fitnessrpg.service.QuestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/quests")
@RequiredArgsConstructor
public class QuestController {

    private final QuestService questService;

    @GetMapping
    public ResponseEntity<response.ApiResponse<List<response.QuestResponse>>> getAllQuests() {
        List<response.QuestResponse> quests = questService.getAllQuests();
        return ResponseEntity.ok(response.ApiResponse.success(quests));
    }

    @PostMapping("/complete")
    public ResponseEntity<response.ApiResponse<response.QuestResponse>> completeQuest(
            @Valid @RequestBody request.CompleteQuestRequest completeQuestRequest) {
        UUID questId = UUID.fromString(completeQuestRequest.getQuestId());
        response.QuestResponse questResponse = questService.completeQuest(questId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(response.ApiResponse.success(questResponse));
    }
}
