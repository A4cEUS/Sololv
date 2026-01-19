package com.fitnessrpg.controller;

import com.fitnessrpg.entity.Quest;
import com.fitnessrpg.repository.QuestRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/diagnostic")
@RequiredArgsConstructor
public class DiagnosticController {

    private final QuestRepository questRepository;
    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/quests")
    public ResponseEntity<Map<String, Object>> diagnoseQuests() {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 1. Check repository count
            long repositoryCount = questRepository.count();
            result.put("repositoryCount", repositoryCount);
            
            // 2. Check repository findAll
            List<Quest> allQuests = questRepository.findAll();
            result.put("repositoryFindAllSize", allQuests.size());
            result.put("repositoryFindAll", allQuests);
            
            // 3. Direct SQL query
            String sql = "SELECT COUNT(*) FROM quests";
            Long directCount = jdbcTemplate.queryForObject(sql, Long.class);
            result.put("directSqlCount", directCount);
            
            // 4. Direct SQL query all rows
            String selectAllSql = "SELECT id, name, exp_reward, stat_reward FROM quests";
            List<Map<String, Object>> directRows = jdbcTemplate.queryForList(selectAllSql);
            result.put("directSqlRows", directRows);
            result.put("directSqlRowsCount", directRows.size());
            
            // 5. Check table exists
            String tableExistsSql = "SELECT EXISTS (SELECT FROM information_schema.tables WHERE table_schema = 'public' AND table_name = 'quests')";
            Boolean tableExists = jdbcTemplate.queryForObject(tableExistsSql, Boolean.class);
            result.put("tableExists", tableExists);
            
            // 6. Check current database
            String currentDbSql = "SELECT current_database()";
            String currentDatabase = jdbcTemplate.queryForObject(currentDbSql, String.class);
            result.put("currentDatabase", currentDatabase);
            
            // 7. Check table structure
            String tableStructureSql = "SELECT column_name, data_type FROM information_schema.columns WHERE table_name = 'quests' ORDER BY ordinal_position";
            List<Map<String, Object>> tableStructure = jdbcTemplate.queryForList(tableStructureSql);
            result.put("tableStructure", tableStructure);
            
            result.put("success", true);
            result.put("message", "Diagnostic completed successfully");
            
        } catch (Exception e) {
            log.error("Diagnostic error", e);
            result.put("success", false);
            result.put("error", e.getMessage());
            result.put("errorClass", e.getClass().getName());
        }
        
        return ResponseEntity.ok(result);
    }
}
