-- Spring Boot Data Initialization
-- This file will automatically insert quests when the application starts
-- Inserts quests only if they don't already exist

INSERT INTO quests (name, exp_reward, stat_reward) SELECT 'Morning Run', 50, 'agility' WHERE NOT EXISTS (SELECT 1 FROM quests WHERE name = 'Morning Run');
INSERT INTO quests (name, exp_reward, stat_reward) SELECT 'Push-ups Challenge', 30, 'strength' WHERE NOT EXISTS (SELECT 1 FROM quests WHERE name = 'Push-ups Challenge');
INSERT INTO quests (name, exp_reward, stat_reward) SELECT 'Meditation Session', 25, 'intelligence' WHERE NOT EXISTS (SELECT 1 FROM quests WHERE name = 'Meditation Session');
INSERT INTO quests (name, exp_reward, stat_reward) SELECT 'Healthy Meal', 20, 'vitality' WHERE NOT EXISTS (SELECT 1 FROM quests WHERE name = 'Healthy Meal');
INSERT INTO quests (name, exp_reward, stat_reward) SELECT 'Evening Walk', 40, 'agility' WHERE NOT EXISTS (SELECT 1 FROM quests WHERE name = 'Evening Walk');
INSERT INTO quests (name, exp_reward, stat_reward) SELECT 'Strength Training', 60, 'strength' WHERE NOT EXISTS (SELECT 1 FROM quests WHERE name = 'Strength Training');
INSERT INTO quests (name, exp_reward, stat_reward) SELECT 'Reading Time', 30, 'intelligence' WHERE NOT EXISTS (SELECT 1 FROM quests WHERE name = 'Reading Time');
INSERT INTO quests (name, exp_reward, stat_reward) SELECT 'Hydration Goal', 15, 'vitality' WHERE NOT EXISTS (SELECT 1 FROM quests WHERE name = 'Hydration Goal');
