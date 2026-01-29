import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, tap } from 'rxjs';
import { Router } from '@angular/router';
import {
    LoginRequest,
    RegisterRequest,
    AuthResponse,
    ApiResponse
} from '../models/interfaces';

@Injectable({
    providedIn: 'root'
})
export class AuthService {
    private apiUrl = 'http://localhost:8080/api/auth';
    private tokenKey = 'jwt_token';
    private currentUserSubject = new BehaviorSubject<AuthResponse | null>(null);
    public currentUser$ = this.currentUserSubject.asObservable();

    constructor(private http: HttpClient, private router: Router) {
        this.loadStoredUser();
    }

    private loadStoredUser(): void {
        const token = this.getToken();
        const userStr = localStorage.getItem('current_user');
        if (token && userStr) {
            const user = JSON.parse(userStr);
            this.currentUserSubject.next(user);
        }
    }

    register(request: RegisterRequest): Observable<ApiResponse<AuthResponse>> {
        return this.http.post<ApiResponse<AuthResponse>>(`${this.apiUrl}/register`, request)
            .pipe(
                tap(response => {
                    if (response.success && response.data) {
                        this.saveToken(response.data.token);
                        this.currentUserSubject.next(response.data);
                        localStorage.setItem('current_user', JSON.stringify(response.data));
                    }
                })
            );
    }

    login(request: LoginRequest): Observable<ApiResponse<AuthResponse>> {
        return this.http.post<ApiResponse<AuthResponse>>(`${this.apiUrl}/login`, request)
            .pipe(
                tap(response => {
                    if (response.success && response.data) {
                        this.saveToken(response.data.token);
                        this.currentUserSubject.next(response.data);
                        localStorage.setItem('current_user', JSON.stringify(response.data));
                    }
                })
            );
    }

    logout(): void {
        localStorage.removeItem(this.tokenKey);
        localStorage.removeItem('current_user');
        this.currentUserSubject.next(null);
        this.router.navigate(['/login']);
    }

    getToken(): string | null {
        return localStorage.getItem(this.tokenKey);
    }

    private saveToken(token: string): void {
        localStorage.setItem(this.tokenKey, token);
    }

    isLoggedIn(): boolean {
        return !!this.getToken();
    }

    isAdmin(): boolean {
        const user = this.currentUserSubject.value;
        return user?.role === 'ADMIN';
    }
}
