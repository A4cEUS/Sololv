-- Database Diagnostic and Data Insertion Script
-- Run this in psql: psql -U postgres -d fitnessrpg -f test-database.sql

-- 1. Check current database
SELECT 'Current Database:' as info, current_database() as value;

-- 2. Check if quests table exists
SELECT 'Table Exists:' as info, 
       EXISTS (
           SELECT FROM information_schema.tables 
           WHERE table_schema = 'public' 
           AND table_name = 'quests'
       ) as value;

-- 3. Check current quest count
SELECT 'Current Quest Count:' as info, COUNT(*)::text as value FROM quests;

-- 4. Show table structure
SELECT 'Table Structure:' as info;
SELECT column_name, data_type, is_nullable 
FROM information_schema.columns 
WHERE table_name = 'quests' 
ORDER BY ordinal_position;

-- 5. Show existing quests (if any)
SELECT 'Existing Quests:' as info;
SELECT * FROM quests;

-- 6. Insert quests (will skip if already exist)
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

-- 7. Verify insertion
SELECT 'After Insertion - Quest Count:' as info, COUNT(*)::text as value FROM quests;

-- 8. Show all quests
SELECT 'All Quests:' as info;
SELECT id, name, exp_reward, stat_reward FROM quests ORDER BY name;
