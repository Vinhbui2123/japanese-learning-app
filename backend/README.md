# Japanese Learning Application - Backend

REST API backend for Japanese vocabulary learning application with Spaced Repetition System (SRS).

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.1**
- **Spring Security + JWT**
- **MySQL 8.0+**
- **Maven**

## Features

- ✅ JWT-based authentication with BCrypt password encryption
- ✅ Role-based access control (USER, ADMIN)
- ✅ Spaced Repetition System (SM-2 algorithm)
- ✅ Vocabulary management (CRUD for admins)
- ✅ Flashcard review system
- ✅ Learning progress tracking
- ✅ User streak tracking

## Getting Started

### Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+

### Database Setup

```sql
CREATE DATABASE japanese_learning;
```

Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### Running the Application

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The server will start on `http://localhost:8080/api`

## API Endpoints

### Authentication

- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

### Learning (Protected)

- `GET /api/learning/flashcards/due` - Get flashcards due for review
- `GET /api/learning/new/{count}` - Get new vocabulary to learn
- `POST /api/learning/flashcards/review` - Submit flashcard review
- `GET /api/learning/stats/due-count` - Count of due reviews
- `GET /api/learning/stats/mastered-count` - Count of mastered words

### Vocabulary Management (Admin Only)

- `GET /api/admin/vocabulary` - List all vocabulary (paginated)
- `POST /api/admin/vocabulary` - Create vocabulary
- `PUT /api/admin/vocabulary/{id}` - Update vocabulary
- `DELETE /api/admin/vocabulary/{id}` - Delete vocabulary
- `GET /api/admin/vocabulary/level/{level}` - Filter by JLPT level

### Progress

- `GET /api/progress/dashboard` - Get user dashboard data
- `GET /api/progress/streak` - Get current study streak

## SRS Algorithm

The application uses a simplified SM-2 (SuperMemo 2) algorithm:

- **Quality Rating**: 1 (Hard), 3 (Medium), 5 (Easy)
- **Interval Calculation**: Based on ease factor and repetitions
- **Ease Factor**: Adjusted based on quality of review (1.3 - 2.5)
- **Status Tracking**: NEW → LEARNING → REVIEW → MASTERED

## Project Structure

```
src/
├── main/
│   ├── java/com/learning/japanese/
│   │   ├── config/          # Security & Web configuration
│   │   ├── controller/      # REST API endpoints
│   │   ├── dto/             # Request/Response DTOs
│   │   ├── exception/       # Exception handlers
│   │   ├── model/           # JPA entities
│   │   ├── repository/      # Data access layer
│   │   ├── security/        # JWT & Authentication
│   │   └── service/         # Business logic
│   └── resources/
│       ├── application.properties
│       └── static/audio/    # Audio files storage
```

## License

MIT
