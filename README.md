# FitnessRPG Backend

A production-ready Spring Boot backend for a gamified fitness mobile application inspired by RPG leveling systems.

## 🚀 Tech Stack

- **Java 17**
- **Spring Boot 4.0.1**
- **Spring Security** (JWT-based authentication)
- **Spring Data JPA** (Hibernate)
- **PostgreSQL**
- **Maven**
- **Lombok**

## 📋 Features

### Authentication & Security
- ✅ Email + password registration
- ✅ BCrypt password hashing
- ✅ Stateless JWT authentication
- ✅ Secure endpoints with role-based access
- ✅ Token expiration & validation

### User Profile & Stats
- ✅ Level system
- ✅ EXP tracking
- ✅ Dynamic EXP requirement calculation
- ✅ Stats: Strength, Agility, Vitality, Intelligence
- ✅ Streak tracking
- ✅ Last completed quest date

### Daily Quest System
- ✅ Quest management in database
- ✅ One completion per day per user
- ✅ EXP and stat rewards
- ✅ Duplicate completion prevention

### Leveling System
- ✅ EXP formula: `expToNext = level × 100`
- ✅ Automatic level-up processing
- ✅ Multi-level support (can level up multiple times in one request)
- ✅ Auto stat increase on level-up (+1 to all stats)

### Streak Logic
- ✅ Backend-driven streak calculation
- ✅ Increments when all quests completed
- ✅ Resets when day is missed
- ✅ Consecutive day tracking

## 📁 Project Structure

```
src/main/java/com/fitnessrpg/
├── Application.java                 # Main Spring Boot application
├── config/
│   ├── JwtUtil.java                # JWT token generation & validation
│   ├── JwtAuthenticationFilter.java # JWT filter for request authentication
│   ├── SecurityConfig.java         # Spring Security configuration
│   └── UserDetailsServiceImpl.java # User details service for Spring Security
├── controller/
│   ├── AuthController.java         # Authentication endpoints
│   ├── UserController.java         # User profile endpoints
│   ├── QuestController.java        # Quest management endpoints
│   └── HealthController.java       # Health check endpoint
├── dto/
│   ├── request.java                # Request DTOs
│   └── response.java               # Response DTOs
├── entity/
│   ├── User.java                   # User entity
│   ├── Quest.java                  # Quest entity
│   └── UserQuestProgress.java      # Quest completion tracking
├── exception/
│   ├── ApiException.java           # Custom exception
│   └── GlobalExceptionHandler.java # Global exception handler
├── repository/
│   ├── UserRepository.java         # User data access
│   ├── QuestRepository.java        # Quest data access
│   └── UserQuestProgressRepository.java # Quest progress data access
└── service/
    ├── AuthService.java            # Authentication business logic
    ├── UserService.java            # User profile & leveling logic
    └── QuestService.java           # Quest completion & streak logic
```

## 🛠️ Setup & Installation

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+

### Database Setup

1. Create PostgreSQL database:
```sql
CREATE DATABASE fitnessrpg;
```

2. Update `application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/fitnessrpg
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. (Optional) Run the schema script to initialize tables:
```bash
psql -U postgres -d fitnessrpg -f src/main/resources/schema.sql
```

### Configuration

1. Update JWT secret in `application.properties`:
```properties
jwt.secret=your-256-bit-secret-key-change-this-in-production
jwt.expiration=86400000  # 24 hours in milliseconds
```

**⚠️ IMPORTANT**: Change the JWT secret in production!

### Running the Application

1. Build the project:
```bash
mvn clean install
```

2. Run the application:
```bash
mvn spring-boot:run
```

Or run the JAR:
```bash
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

The API will be available at: `http://localhost:8080/api`

## 📡 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### User
- `GET /api/user/profile` - Get user profile (requires authentication)

### Quests
- `GET /api/quests` - Get all quests (requires authentication)
- `POST /api/quests/complete` - Complete a quest (requires authentication)

### Health
- `GET /api/health` - Health check

See [API_DOCUMENTATION.md](./API_DOCUMENTATION.md) for detailed API documentation with request/response examples.

## 🔒 Security

- All endpoints except `/api/auth/**` and `/api/health` require JWT authentication
- Passwords are hashed using BCrypt
- JWT tokens expire after 24 hours (configurable)
- Stateless authentication (no server-side sessions)

## 🎮 Game Mechanics

### Leveling System
- **EXP Formula**: `expToNext = level × 100`
- **Level-Up**: When EXP >= expToNext, user levels up
- **Multi-Level Support**: Can level up multiple times in one transaction
- **Auto Stat Increase**: On level-up, all stats increase by +1

### Quest System
- Quests are stored in the database
- Each quest can be completed once per day
- Completing a quest grants:
  - EXP (quest-specific)
  - Stat increase (+1 to quest's stat reward)

### Streak System
- Streak increments when all daily quests are completed
- Streak resets if a day is missed
- Backend-driven (no client manipulation possible)

## 🧪 Testing

### Sample API Requests

#### Register User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

#### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

#### Get Profile (with token)
```bash
curl -X GET http://localhost:8080/api/user/profile \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

#### Get All Quests
```bash
curl -X GET http://localhost:8080/api/quests \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
```

#### Complete Quest
```bash
curl -X POST http://localhost:8080/api/quests/complete \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -H "Content-Type: application/json" \
  -d '{
    "questId": "QUEST_UUID_HERE"
  }'
```

## 📊 Database Schema

### Users Table
- `id` (UUID, Primary Key)
- `email` (VARCHAR, Unique)
- `password` (VARCHAR, BCrypt hashed)
- `role` (VARCHAR)
- `level` (INTEGER)
- `exp` (INTEGER)
- `exp_to_next` (INTEGER)
- `strength`, `agility`, `vitality`, `intelligence` (INTEGER)
- `streak` (INTEGER)
- `last_completed_date` (DATE)

### Quests Table
- `id` (UUID, Primary Key)
- `name` (VARCHAR)
- `exp_reward` (INTEGER)
- `stat_reward` (VARCHAR)

### User Quest Progress Table
- `id` (UUID, Primary Key)
- `user_id` (UUID, Foreign Key)
- `quest_id` (UUID, Foreign Key)
- `completed_date` (DATE)
- Unique constraint on (user_id, quest_id, completed_date)

## 🚀 Deployment

### Production Checklist
- [ ] Change JWT secret to a secure random value
- [ ] Update database credentials
- [ ] Set `spring.jpa.hibernate.ddl-auto=validate` (or use migrations)
- [ ] Configure proper logging levels
- [ ] Set up connection pooling
- [ ] Enable HTTPS
- [ ] Configure CORS for your Flutter app domain
- [ ] Set up monitoring and health checks

### Environment Variables
Consider using environment variables for sensitive configuration:
```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
jwt.secret=${JWT_SECRET}
```

## 📝 Notes

- This backend is designed to be consumed by a Flutter mobile app
- All business logic is server-side to prevent client manipulation
- The system supports multiple level-ups in a single transaction
- Streak logic is completely backend-driven
- No copyrighted content or references are included

## 📄 License

This project is provided as-is for educational and development purposes.

## 🤝 Contributing

This is a production-ready backend template. Customize as needed for your specific requirements.

