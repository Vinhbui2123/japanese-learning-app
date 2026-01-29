import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {
    ApiResponse,
    LearningProgress,
    Vocabulary,
    ReviewRequest,
    DashboardData
} from '../models/interfaces';

@Injectable({
    providedIn: 'root'
})
export class ApiService {
    private apiUrl = 'http://localhost:8080/api';

    constructor(private http: HttpClient) { }

    // Learning endpoints
    getDueFlashcards(): Observable<ApiResponse<LearningProgress[]>> {
        return this.http.get<ApiResponse<LearningProgress[]>>(`${this.apiUrl}/learning/flashcards/due`);
    }

    getNewVocabulary(count: number): Observable<ApiResponse<Vocabulary[]>> {
        return this.http.get<ApiResponse<Vocabulary[]>>(`${this.apiUrl}/learning/new/${count}`);
    }

    reviewFlashcard(request: ReviewRequest): Observable<ApiResponse<LearningProgress>> {
        return this.http.post<ApiResponse<LearningProgress>>(`${this.apiUrl}/learning/flashcards/review`, request);
    }

    getDueCount(): Observable<ApiResponse<number>> {
        return this.http.get<ApiResponse<number>>(`${this.apiUrl}/learning/stats/due-count`);
    }

    getMasteredCount(): Observable<ApiResponse<number>> {
        return this.http.get<ApiResponse<number>>(`${this.apiUrl}/learning/stats/mastered-count`);
    }

    getAllVocabularyForLearning(level?: string): Observable<ApiResponse<Vocabulary[]>> {
        const url = level
            ? `${this.apiUrl}/learning/vocabulary?level=${level}`
            : `${this.apiUrl}/learning/vocabulary`;
        return this.http.get<ApiResponse<Vocabulary[]>>(url);
    }

    // Progress endpoints
    getDashboard(): Observable<ApiResponse<DashboardData>> {
        return this.http.get<ApiResponse<DashboardData>>(`${this.apiUrl}/progress/dashboard`);
    }

    getStreak(): Observable<ApiResponse<number>> {
        return this.http.get<ApiResponse<number>>(`${this.apiUrl}/progress/streak`);
    }

    // Admin - Vocabulary endpoints
    getAllVocabulary(page: number = 0, size: number = 20): Observable<ApiResponse<any>> {
        return this.http.get<ApiResponse<any>>(`${this.apiUrl}/admin/vocabulary?page=${page}&size=${size}`);
    }

    createVocabulary(vocabulary: Vocabulary): Observable<ApiResponse<Vocabulary>> {
        return this.http.post<ApiResponse<Vocabulary>>(`${this.apiUrl}/admin/vocabulary`, vocabulary);
    }

    updateVocabulary(id: number, vocabulary: Vocabulary): Observable<ApiResponse<Vocabulary>> {
        return this.http.put<ApiResponse<Vocabulary>>(`${this.apiUrl}/admin/vocabulary/${id}`, vocabulary);
    }

    deleteVocabulary(id: number): Observable<ApiResponse<void>> {
        return this.http.delete<ApiResponse<void>>(`${this.apiUrl}/admin/vocabulary/${id}`);
    }

    // Quiz endpoints
    getQuizQuestions(level?: string, count: number = 10): Observable<ApiResponse<any[]>> {
        let url = `${this.apiUrl}/quiz/questions?count=${count}`;
        if (level) {
            url += `&level=${level}`;
        }
        return this.http.get<ApiResponse<any[]>>(url);
    }

    submitQuiz(request: any): Observable<ApiResponse<any>> {
        return this.http.post<ApiResponse<any>>(`${this.apiUrl}/quiz/submit`, request);
    }
}
