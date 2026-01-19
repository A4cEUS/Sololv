-- Insert Sample Quests into fitnessrpg database
-- Run this in pgAdmin Query Tool or psql

-- Connect to fitnessrpg database first: \c fitnessrpg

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

-- Verify insertion
SELECT COUNT(*) as total_quests FROM quests;
SELECT * FROM quests ORDER BY name;
