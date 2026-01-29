import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { ApiService } from '../../../core/services/api.service';
import { LearningProgress, Vocabulary } from '../../../core/models/interfaces';

@Component({
    selector: 'app-flashcard',
    standalone: true,
    imports: [CommonModule],
    templateUrl: './flashcard.component.html',
    styleUrl: './flashcard.component.css'
})
export class FlashcardComponent implements OnInit {
    currentCard: LearningProgress | Vocabulary | null = null;
    isFlipped: boolean = false;
    showRating: boolean = false;
    loading: boolean = true;
    dueCards: LearningProgress[] = [];
    allCards: Vocabulary[] = [];
    currentIndex: number = 0;
    completed: boolean = false;

    // Mode toggle: 'due' for due cards only, 'all' for browse all vocabulary
    mode: 'due' | 'all' = 'all';
    selectedLevel: string = '';

    constructor(
        private apiService: ApiService,
        private router: Router
    ) { }

    ngOnInit(): void {
        this.loadFlashcards();
    }

    setMode(newMode: 'due' | 'all'): void {
        if (this.mode !== newMode) {
            this.mode = newMode;
            this.currentIndex = 0;
            this.isFlipped = false;
            this.showRating = false;
            this.completed = false;
            this.loadFlashcards();
        }
    }

    setLevel(level: string): void {
        this.selectedLevel = level;
        if (this.mode === 'all') {
            this.currentIndex = 0;
            this.isFlipped = false;
            this.showRating = false;
            this.completed = false;
            this.loadFlashcards();
        }
    }

    loadFlashcards(): void {
        this.loading = true;

        if (this.mode === 'due') {
            this.loadDueCards();
        } else {
            this.loadAllCards();
        }
    }

    loadDueCards(): void {
        this.apiService.getDueFlashcards().subscribe({
            next: (response) => {
                if (response.success && response.data.length > 0) {
                    this.dueCards = response.data;
                    this.currentCard = this.dueCards[0];
                    this.loading = false;
                } else {
                    this.completed = true;
                    this.loading = false;
                }
            },
            error: () => {
                this.completed = true;
                this.loading = false;
            }
        });
    }

    loadAllCards(): void {
        const level = this.selectedLevel || undefined;
        this.apiService.getAllVocabularyForLearning(level).subscribe({
            next: (response) => {
                if (response.success && response.data.length > 0) {
                    this.allCards = response.data;
                    this.currentCard = this.allCards[0];
                    this.loading = false;
                } else {
                    this.completed = true;
                    this.loading = false;
                }
            },
            error: () => {
                this.completed = true;
                this.loading = false;
            }
        });
    }

    flipCard(): void {
        this.isFlipped = !this.isFlipped;
        if (this.isFlipped) {
            this.playAudio();
            if (this.mode === 'due') {
                this.showRating = true;
            }
        }
    }

    playAudio(): void {
        const vocab = this.getVocabulary();
        if (vocab?.audioUrl) {
            const audio = new Audio(`http://localhost:8080${vocab.audioUrl}`);
            audio.play().catch(err => console.log('Audio playback failed', err));
        }
    }

    rateCard(quality: number): void {
        const vocab = this.getVocabulary();
        if (!vocab) return;

        this.apiService.reviewFlashcard({
            vocabularyId: vocab.id,
            quality: quality
        }).subscribe({
            next: () => {
                this.nextCard();
            }
        });
    }

    nextCard(): void {
        this.currentIndex++;
        const cards = this.mode === 'due' ? this.dueCards : this.allCards;

        if (this.currentIndex < cards.length) {
            this.currentCard = cards[this.currentIndex];
            this.isFlipped = false;
            this.showRating = false;
        } else {
            this.completed = true;
        }
    }

    prevCard(): void {
        if (this.currentIndex > 0) {
            this.currentIndex--;
            const cards = this.mode === 'due' ? this.dueCards : this.allCards;
            this.currentCard = cards[this.currentIndex];
            this.isFlipped = false;
            this.showRating = false;
        }
    }

    getVocabulary(): Vocabulary | null {
        if (!this.currentCard) return null;

        if ('vocabulary' in this.currentCard) {
            return (this.currentCard as LearningProgress).vocabulary;
        }
        return this.currentCard as Vocabulary;
    }

    getTotalCards(): number {
        return this.mode === 'due' ? this.dueCards.length : this.allCards.length;
    }

    goToDashboard(): void {
        this.router.navigate(['/dashboard']);
    }
}
