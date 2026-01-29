import { Routes } from '@angular/router';
import { authGuard, adminGuard } from './core/guards/auth.guard';

export const routes: Routes = [
    { path: '', redirectTo: '/login', pathMatch: 'full' },
    {
        path: 'login',
        loadComponent: () => import('./features/auth/login/login.component')
            .then(m => m.LoginComponent)
    },
    {
        path: 'register',
        loadComponent: () => import('./features/auth/register/register.component')
            .then(m => m.RegisterComponent)
    },
    {
        path: 'dashboard',
        loadComponent: () => import('./features/dashboard/dashboard.component')
            .then(m => m.DashboardComponent),
        canActivate: [authGuard]
    },
    {
        path: 'flashcards',
        loadComponent: () => import('./features/learning/flashcard/flashcard.component')
            .then(m => m.FlashcardComponent),
        canActivate: [authGuard]
    },
    {
        path: 'quiz',
        loadComponent: () => import('./features/learning/quiz/quiz.component')
            .then(m => m.QuizComponent),
        canActivate: [authGuard]
    },
    {
        path: 'admin/vocabulary',
        loadComponent: () => import('./features/admin/vocabulary-management/vocabulary-management.component')
            .then(m => m.VocabularyManagementComponent),
        canActivate: [authGuard, adminGuard]
    }
];
