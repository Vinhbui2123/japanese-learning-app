export interface User {
    id: number;
    username: string;
    email: string;
    role: string;
    currentStreak: number;
}

export interface Vocabulary {
    id: number;
    kanji: string;
    furigana: string;
    meaning: string;
    exampleSentence?: string;
    audioUrl?: string;
    levelId: string;
    topic?: string;
}

export interface LearningProgress {
    id: number;
    vocabulary: Vocabulary;
    easeFactor: number;
    interval: number;
    repetitions: number;
    nextReviewDate: string;
    lastReviewedAt?: string;
    status: 'NEW' | 'LEARNING' | 'REVIEW' | 'MASTERED';
}

export interface ApiResponse<T> {
    success: boolean;
    message: string;
    data: T;
}

export interface AuthResponse {
    token: string;
    type: string;
    id: number;
    username: string;
    email: string;
    role: string;
}

export interface RegisterRequest {
    username: string;
    email: string;
    password: string;
}

export interface LoginRequest {
    username: string;
    password: string;
}

export interface ReviewRequest {
    vocabularyId: number;
    quality: number;
}

export interface DashboardData {
    username: string;
    currentStreak: number;
    lastStudyDate: string;
}

// Quiz interfaces
export interface QuizQuestion {
    vocabularyId: number;
    questionType: 'KANJI_TO_MEANING' | 'MEANING_TO_KANJI';
    question: string;
    correctAnswer: string;
    options: string[];
    levelId: string;
}

export interface QuizAnswer {
    vocabularyId: number;
    userAnswer: string;
}

export interface QuizSubmitRequest {
    answers: QuizAnswer[];
}

export interface QuizResult {
    totalQuestions: number;
    correctAnswers: number;
    score: number;
    message: string;
}

