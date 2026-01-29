# Japanese Learning Frontend

Angular 17 frontend for Japanese vocabulary learning application.

## Quick Start

```bash
# Install dependencies
npm install

# Run development server
npm start
```

Application will be available at `http://localhost:4200`

## Backend API

Make sure the Spring Boot backend is running on `http://localhost:8080/api`

## Features

- 🔐 JWT Authentication
- 📚 Flashcard Learning Mode
- 🔄 Spaced Repetition System (SRS)
- 📊 Progress Dashboard
- 🎯 Streak Tracking
- 👑 Admin Panel (Vocabulary Management)

## Default Admin Account

After backend setup, create an admin account:

1. Register a normal user
2. Update role in MySQL:
```sql
UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';
```

## Project Structure

```
src/app/
├── core/           # Services, guards, interceptors
├── features/       # Feature modules (auth, learning, admin)
├── shared/         # Shared components and utilities
└── app.routes.ts   # Route configuration
```

## Tech Stack

- Angular 17+
- TypeScript
- RxJS
- Angular Router
- HTTP Client

## License

MIT
