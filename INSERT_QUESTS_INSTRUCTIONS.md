# How to Insert Quests into Database

## Option 1: Using pgAdmin (Easiest)

1. Open **pgAdmin 4**
2. Connect to your PostgreSQL server
3. Navigate to: **Servers → PostgreSQL → Databases → fitnessrpg**
4. Right-click on **fitnessrpg** → **Query Tool**
5. Copy and paste this SQL:

```sql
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
```

6. Click **Execute** (F5) or click the play button
7. Verify: Run `SELECT * FROM quests;` to see all 8 quests

---

## Option 2: Using psql Command Line

### Find psql location:
- **Windows**: Usually at `C:\Program Files\PostgreSQL\15\bin\psql.exe` (or version 14, 13, etc.)

### Run this command:
```bash
"C:\Program Files\PostgreSQL\15\bin\psql.exe" -U postgres -d fitnessrpg -c "INSERT INTO quests (name, exp_reward, stat_reward) VALUES ('Morning Run', 50, 'agility'), ('Push-ups Challenge', 30, 'strength'), ('Meditation Session', 25, 'intelligence'), ('Healthy Meal', 20, 'vitality'), ('Evening Walk', 40, 'agility'), ('Strength Training', 60, 'strength'), ('Reading Time', 30, 'intelligence'), ('Hydration Goal', 15, 'vitality') ON CONFLICT DO NOTHING;"
```

### Or use the SQL file:
```bash
"C:\Program Files\PostgreSQL\15\bin\psql.exe" -U postgres -d fitnessrpg -f insert-quests.sql
```

---

## Option 3: Add psql to PATH (One-time setup)

1. Find PostgreSQL installation (usually `C:\Program Files\PostgreSQL\15\bin`)
2. Add to Windows PATH:
   - Right-click **This PC** → **Properties**
   - **Advanced system settings** → **Environment Variables**
   - Under **System Variables**, find **Path** → **Edit**
   - **New** → Add: `C:\Program Files\PostgreSQL\15\bin`
   - **OK** → Restart terminal
3. Then run: `psql -U postgres -d fitnessrpg -f insert-quests.sql`

---

## Option 4: Using Spring Boot Data Initialization

Create a file `src/main/resources/data.sql`:

```sql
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
```

Then add to `application.properties`:
```properties
spring.sql.init.mode=always
spring.jpa.defer-datasource-initialization=true
```

---

## Verify After Insertion

Run this query:
```sql
SELECT COUNT(*) FROM quests;  -- Should return 8
SELECT * FROM quests;         -- Should show all 8 quests
```

Then test your API:
```bash
curl -X GET http://localhost:8080/api/quests \
  -H "Authorization: Bearer YOUR_TOKEN"
```

---

## Quick Copy-Paste SQL

```sql
INSERT INTO quests (name, exp_reward, stat_reward) VALUES ('Morning Run', 50, 'agility'), ('Push-ups Challenge', 30, 'strength'), ('Meditation Session', 25, 'intelligence'), ('Healthy Meal', 20, 'vitality'), ('Evening Walk', 40, 'agility'), ('Strength Training', 60, 'strength'), ('Reading Time', 30, 'intelligence'), ('Hydration Goal', 15, 'vitality') ON CONFLICT DO NOTHING;
```
