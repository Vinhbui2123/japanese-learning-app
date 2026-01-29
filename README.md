# 🇯🇵 Japanese Vocabulary Learning Web Application

Full-stack web application for learning Japanese vocabulary using **Spaced Repetition System (SRS)** with Spring Boot + Angular.

## 🌟 Features

- ✅ **Spaced Repetition System** - SM-2 algorithm for optimal memory retention
- ✅ **JWT Authentication** - Secure login with BCrypt password hashing
- ✅ **Flashcard Learning** - Interactive 3D flip cards with audio support
- ✅ **Progress Tracking** - Streak counter and statistics dashboard
- ✅ **Admin Panel** - CRUD operations for vocabulary management
- ✅ **Role-Based Access** - USER and ADMIN roles
- ✅ **Modern UI** - Gradient backgrounds, animations, responsive design

---

## 🏗️ Tech Stack

### Backend
- **Java 17**
- **Spring Boot 3.2.1**
- **Spring Security** + JWT (JJWT 0.12.3)
- **Spring Data JPA** + Hibernate
- **MySQL 8.0**
- **Maven**
- **Lombok**

### Frontend
- **Angular 17**
- **TypeScript**
- **RxJS**
- **Standalone Components**
- **CSS3** (Gradients, Animations)

---

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- MySQL 8.0+
- Node.js 18+ & npm
- Maven 3.6+

### 1. Database Setup

```sql
CREATE DATABASE japanese_learning;
```

### 2. Backend Setup

```bash
cd backend

# Update MySQL credentials in src/main/resources/application.properties
# spring.datasource.username=YOUR_USERNAME
# spring.datasource.password=YOUR_PASSWORD

# Run Spring Boot
mvn spring-boot:run
```

Backend runs on `http://localhost:8080/api`

### 3. Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Run Angular dev server
npm start
```

Frontend runs on `http://localhost:4200`

---

## 📖 Usage Guide

### First Time Setup

1. **Register** a new account at `http://localhost:4200/register`
2. Login with your credentials
3. Start learning from the **Dashboard**

### Admin Access

To create an admin account:

```sql
-- After registering a normal user, update their role:
UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';
```

Admin users can access vocabulary management at `/admin/vocabulary`

### Learning Flow

1. **Dashboard** → Click "Start Learning"
2. **Flashcard** appears with Kanji
3. Click card to **flip** and see meaning
4. Rate difficulty: **Hard** / **Medium** / **Easy**
5. System schedules next review based on SRS algorithm

---

## 🗄️ Database Schema

| Table | Description |
|-------|-------------|
| `users` | User accounts, roles, streak data |
| `vocabulary` | Japanese words (kanji, furigana, meaning, audio) |
| `learning_progress` | SRS state (ease factor, interval, next review) |
| `quiz_questions` | Quiz data (future enhancement) |
| `quiz_attempts` | Quiz history (future enhancement) |

---

## 🔐 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

### Learning (Protected)
- `GET /api/learning/flashcards/due` - Get due flashcards
- `POST /api/learning/flashcards/review` - Submit review rating
- `GET /api/learning/stats/due-count` - Count due reviews
- `GET /api/learning/stats/mastered-count` - Count mastered words

### Progress
- `GET /api/progress/dashboard` - User dashboard data
- `GET /api/progress/streak` - Current study streak

### Admin (ADMIN Only)
- `GET /api/admin/vocabulary` - List vocabulary (paginated)
- `POST /api/admin/vocabulary` - Create vocabulary
- `PUT /api/admin/vocabulary/{id}` - Update vocabulary
- `DELETE /api/admin/vocabulary/{id}` - Delete vocabulary

---

## 🧠 SRS Algorithm

Uses simplified **SM-2 (SuperMemo 2)** algorithm:

| Rating | Interval | Description |
|--------|----------|-------------|
| Hard (1) | 1 day | Difficult to remember |
| Medium (3) | 6 days | Some effort to recall |
| Easy (5) | 4+ days | Easy to remember |

**Formula:**
```
If quality >= 3 (correct):
  - First review: interval = 1 day
  - Second review: interval = 6 days
  - Later reviews: interval = previous_interval × ease_factor

Ease Factor adjusted by: 
  EF' = EF + (0.1 - (5-quality) × (0.08 + (5-quality) × 0.02))
  (Minimum EF: 1.3)
```

---

## 📁 Project Structure

```
japanese-learning-app/
├── backend/
│   ├── src/main/java/com/learning/japanese/
│   │   ├── config/          # SecurityConfig, WebConfig
│   │   ├── controller/      # REST APIs
│   │   ├── dto/             # Request/Response objects
│   │   ├── exception/       # Error handling
│   │   ├── model/           # JPA Entities
│   │   ├── repository/      # Data access layer
│   │   ├── security/        # JWT implementation
│   │   └── service/         # Business logic + SRS
│   ├── pom.xml
│   └── README.md
│
└── frontend/
    ├── src/app/
    │   ├── core/            # Services, Guards, Interceptors
    │   │   ├── guards/      # Auth guard
    │   │   ├── interceptors/ # JWT interceptor
    │   │   ├── models/      # TypeScript interfaces
    │   │   └── services/    # Auth, API services
    │   └── features/
    │       ├── auth/        # Login, Register
    │       ├── dashboard/   # User dashboard
    │       ├── learning/    # Flashcard component
    │       └── admin/       # Vocabulary management
    ├── package.json
    └── README.md
```

---

## 🎯 Key Learning Points

This project demonstrates:

- ✅ **Layered Architecture** (Controller → Service → Repository)
- ✅ **JWT-based Authentication** with Spring Security
- ✅ **RESTful API** design with consistent responses
- ✅ **JPA Relationships** (Many-to-One, unique constraints)
- ✅ **Custom Queries** with `@Query` annotations
- ✅ **Global Exception Handling** (`@RestControllerAdvice`)
- ✅ **Angular Services & RxJS** for state management
- ✅ **Route Guards** for authentication/authorization
- ✅ **HTTP Interceptors** for token attachment

---

## 🔜 Future Enhancements

- [ ] Quiz system (multiple choice, fill-in-blank)
- [ ] Chart.js integration for progress visualization
- [ ] Audio file upload for vocabulary
- [ ] Cloud storage integration (AWS S3)
- [ ] Mobile app (React Native/Flutter)
- [ ] Dark mode theme
- [ ] Export/Import vocabulary decks
- [ ] Gamification (levels, badges)

---

## 📝 License

MIT

---

## 👨‍💻 Author

Built as a learning project to master **Java Spring Boot** development with real-world application features.

**Happy Learning! 🚀**
