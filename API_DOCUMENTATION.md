# FitnessRPG API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication
All protected endpoints require a JWT token in the Authorization header:
```
Authorization: Bearer <token>
```

---

## 1. Authentication Endpoints

### 1.1 Register User
**POST** `/api/auth/register`

**Request Body:**
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": null,
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "email": "user@example.com"
  }
}
```

**Error Response (409 Conflict):**
```json
{
  "success": false,
  "message": "Email already exists",
  "data": null
}
```

---

### 1.2 Login
**POST** `/api/auth/login`

**Request Body:**
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": null,
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "email": "user@example.com"
  }
}
```

**Error Response (401 Unauthorized):**
```json
{
  "success": false,
  "message": "Invalid credentials",
  "data": null
}
```

---

## 2. User Endpoints

### 2.1 Get User Profile
**GET** `/api/user/profile`

**Headers:**
```
Authorization: Bearer <token>
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": null,
  "data": {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "email": "user@example.com",
    "level": 5,
    "exp": 250,
    "expToNext": 500,
    "strength": 8,
    "agility": 7,
    "vitality": 6,
    "intelligence": 5,
    "streak": 3,
    "lastCompletedDate": "2024-01-15"
  }
}
```

**Error Response (401 Unauthorized):**
```json
{
  "success": false,
  "message": "Invalid credentials",
  "data": null
}
```

---

## 3. Quest Endpoints

### 3.1 Get All Quests
**GET** `/api/quests`

**Headers:**
```
Authorization: Bearer <token>
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": null,
  "data": [
    {
      "id": "660e8400-e29b-41d4-a716-446655440000",
      "name": "Morning Run",
      "expReward": 50,
      "statReward": "agility",
      "completedToday": false
    },
    {
      "id": "770e8400-e29b-41d4-a716-446655440000",
      "name": "Push-ups Challenge",
      "expReward": 30,
      "statReward": "strength",
      "completedToday": true
    },
    {
      "id": "880e8400-e29b-41d4-a716-446655440000",
      "name": "Meditation Session",
      "expReward": 25,
      "statReward": "intelligence",
      "completedToday": false
    }
  ]
}
```

---

### 3.2 Complete Quest
**POST** `/api/quests/complete`

**Headers:**
```
Authorization: Bearer <token>
```

**Request Body:**
```json
{
  "questId": "660e8400-e29b-41d4-a716-446655440000"
}
```

**Response (200 OK):**
```json
{
  "success": true,
  "message": null,
  "data": {
    "id": "660e8400-e29b-41d4-a716-446655440000",
    "name": "Morning Run",
    "expReward": 50,
    "statReward": "agility",
    "completedToday": true
  }
}
```

**Error Responses:**

**Quest Already Completed (409 Conflict):**
```json
{
  "success": false,
  "message": "Quest already completed today",
  "data": null
}
```

**Quest Not Found (404 Not Found):**
```json
{
  "success": false,
  "message": "Quest not found",
  "data": null
}
```

**Validation Error (400 Bad Request):**
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "questId": "Quest ID is required"
  }
}
```

---

## 4. Health Check

### 4.1 Health Endpoint
**GET** `/api/health`

**Response (200 OK):**
```json
{
  "status": "UP",
  "service": "FitnessRPG API"
}
```

---

## Error Response Format

All error responses follow this format:
```json
{
  "success": false,
  "message": "Error message here",
  "data": null
}
```

For validation errors, the `data` field contains a map of field errors:
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "email": "Email must be valid",
    "password": "Password must be at least 6 characters"
  }
}
```

---

## HTTP Status Codes

- `200 OK` - Successful request
- `201 Created` - Resource created successfully
- `400 Bad Request` - Validation error or invalid input
- `401 Unauthorized` - Authentication required or invalid token
- `404 Not Found` - Resource not found
- `409 Conflict` - Resource conflict (e.g., duplicate email, quest already completed)
- `500 Internal Server Error` - Server error

---

## Leveling System

### EXP Formula
- `expToNext = level × 100`
- Example: Level 1 requires 100 EXP, Level 2 requires 200 EXP, etc.

### Level-Up Behavior
When a user levels up:
1. Level increases by 1
2. EXP requirement recalculated: `expToNext = newLevel × 100`
3. All stats automatically increase by 1:
   - Strength +1
   - Agility +1
   - Vitality +1
4. Supports multiple level-ups in a single transaction

### Example Level-Up Scenario
- User at Level 1 with 0 EXP
- Completes quest granting 350 EXP
- Result: Level 3 with 50 EXP remaining
  - Level 1 → 2: 100 EXP used, 250 EXP remaining
  - Level 2 → 3: 200 EXP used, 50 EXP remaining
  - New `expToNext`: 300 (Level 3 × 100)

---

## Streak System

### Streak Rules
1. **Increment**: Completing all daily quests increments the streak
2. **Reset**: Missing a day (not completing all quests) resets streak to 1
3. **Consecutive Days**: Streak only increments on consecutive days
4. **Backend-Driven**: All streak logic is handled server-side

### Example
- Day 1: Complete all 8 quests → Streak = 1
- Day 2: Complete all 8 quests → Streak = 2
- Day 3: Complete only 5 quests → Streak = 1 (reset)
- Day 4: Complete all 8 quests → Streak = 1 (new streak)

---

## Quest Completion Rules

1. Each quest can be completed **once per day** per user
2. Duplicate completion is blocked at the backend level
3. Completing a quest grants:
   - EXP (as specified in quest)
   - Stat increase (+1 to the quest's stat reward)
4. Quest completion is tracked by date

---

## Stat Types

Valid stat rewards:
- `strength`
- `agility`
- `vitality`
- `intelligence`

