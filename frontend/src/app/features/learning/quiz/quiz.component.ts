import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ApiService } from '../../../core/services/api.service';
import { QuizQuestion, QuizAnswer, QuizResult } from '../../../core/models/interfaces';

@Component({
    selector: 'app-quiz',
    standalone: true,
    imports: [CommonModule, FormsModule],
    templateUrl: './quiz.component.html',
    styleUrl: './quiz.component.css'
})
export class QuizComponent implements OnInit {
    // Quiz states
    currentState: 'setup' | 'playing' | 'result' = 'setup';

    // Setup
    selectedLevel: string = '';
    questionCount: number = 10;

    // Playing
    questions: QuizQuestion[] = [];
    currentQuestionIndex: number = 0;
    answers: QuizAnswer[] = [];
    selectedAnswer: string | null = null;
    loading: boolean = false;

    // Result
    result: QuizResult | null = null;

    constructor(
        private apiService: ApiService,
        private router: Router
    ) { }

    ngOnInit(): void { }

    startQuiz(): void {
        this.loading = true;
        this.apiService.getQuizQuestions(this.selectedLevel || undefined, this.questionCount).subscribe({
            next: (response) => {
                if (response.success && response.data.length > 0) {
                    this.questions = response.data;
                    this.currentQuestionIndex = 0;
                    this.answers = [];
                    this.currentState = 'playing';
                }
                this.loading = false;
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    selectAnswer(answer: string): void {
        this.selectedAnswer = answer;
    }

    submitAnswer(): void {
        if (!this.selectedAnswer) return;

        const currentQuestion = this.questions[this.currentQuestionIndex];
        this.answers.push({
            vocabularyId: currentQuestion.vocabularyId,
            userAnswer: this.selectedAnswer
        });

        this.selectedAnswer = null;

        if (this.currentQuestionIndex < this.questions.length - 1) {
            this.currentQuestionIndex++;
        } else {
            this.submitQuiz();
        }
    }

    submitQuiz(): void {
        this.loading = true;
        this.apiService.submitQuiz({ answers: this.answers }).subscribe({
            next: (response) => {
                if (response.success) {
                    this.result = response.data;
                    this.currentState = 'result';
                }
                this.loading = false;
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    getCurrentQuestion(): QuizQuestion | null {
        return this.questions[this.currentQuestionIndex] || null;
    }

    isAnswerCorrect(answer: QuizAnswer): boolean {
        const question = this.questions.find(q => q.vocabularyId === answer.vocabularyId);
        return question?.correctAnswer === answer.userAnswer;
    }

    restartQuiz(): void {
        this.currentState = 'setup';
        this.questions = [];
        this.answers = [];
        this.result = null;
        this.currentQuestionIndex = 0;
    }

    goToDashboard(): void {
        this.router.navigate(['/dashboard']);
    }

    getScoreClass(): string {
        if (!this.result) return '';
        if (this.result.score >= 90) return 'excellent';
        if (this.result.score >= 70) return 'good';
        if (this.result.score >= 50) return 'average';
        return 'needs-work';
    }
}
