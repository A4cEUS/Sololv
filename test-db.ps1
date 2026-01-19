# Database Test Script for FitnessRPG
# This script will check and insert quests into the database

Write-Host "=== FitnessRPG Database Diagnostic ===" -ForegroundColor Cyan
Write-Host ""

# Test database connection and insert quests
$dbName = "fitnessrpg"
$dbUser = "postgres"

Write-Host "Connecting to database: $dbName" -ForegroundColor Yellow

# Run SQL commands
$sqlCommands = @"
-- Check current database
SELECT 'Current Database:' as info, current_database() as value;

-- Check quest count
SELECT 'Current Quest Count:' as info, COUNT(*)::text as value FROM quests;

-- Insert quests
INSERT INTO quests (name, exp_reward, stat_reward) VALUES
    ('Morning Run', 50, 'agility'),
    ('Push-ups Challenge', 30, 'strength'),
    ('Meditation Session', 25, 'intelligence'),
    ('Healthy Meal', 20, 'vitality'),
    ('Evening Walk', 40, 'agility'),
    ('Strength Training', 60, 'strength'),
    ('Reading Time', 30, 'intelligence'),
    ('Hydration Goal', 15, 'vitality')
ON CONFLICT DO NOTHING;

-- Verify
SELECT 'After Insertion:' as info, COUNT(*)::text as value FROM quests;
"@

Write-Host "Executing SQL commands..." -ForegroundColor Yellow
psql -U $dbUser -d $dbName -c $sqlCommands

Write-Host ""
Write-Host "=== Next Steps ===" -ForegroundColor Cyan
Write-Host "1. Restart your Spring Boot application" -ForegroundColor White
Write-Host "2. Test diagnostic endpoint: GET http://localhost:8080/api/diagnostic/quests" -ForegroundColor White
Write-Host "3. Use your JWT token in Authorization header" -ForegroundColor White
