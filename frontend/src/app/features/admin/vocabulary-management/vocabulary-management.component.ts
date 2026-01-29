import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ApiService } from '../../../core/services/api.service';
import { Vocabulary } from '../../../core/models/interfaces';

@Component({
    selector: 'app-vocabulary-management',
    standalone: true,
    imports: [CommonModule, FormsModule],
    templateUrl: './vocabulary-management.component.html',
    styleUrl: './vocabulary-management.component.css'
})
export class VocabularyManagementComponent implements OnInit {
    vocabularyList: Vocabulary[] = [];
    loading: boolean = true;
    showForm: boolean = false;
    editMode: boolean = false;
    currentVocab: Vocabulary = this.getEmptyVocab();

    constructor(
        private apiService: ApiService,
        private router: Router
    ) { }

    ngOnInit(): void {
        this.loadVocabulary();
    }

    getEmptyVocab(): Vocabulary {
        return {
            id: 0,
            kanji: '',
            furigana: '',
            meaning: '',
            exampleSentence: '',
            audioUrl: '',
            levelId: 'N5',
            topic: ''
        };
    }

    loadVocabulary(): void {
        this.apiService.getAllVocabulary(0, 50).subscribe({
            next: (response) => {
                if (response.success) {
                    this.vocabularyList = response.data.content || [];
                    this.loading = false;
                }
            },
            error: () => {
                this.loading = false;
            }
        });
    }

    openForm(vocab?: Vocabulary): void {
        if (vocab) {
            this.currentVocab = { ...vocab };
            this.editMode = true;
        } else {
            this.currentVocab = this.getEmptyVocab();
            this.editMode = false;
        }
        this.showForm = true;
    }

    closeForm(): void {
        this.showForm = false;
        this.currentVocab = this.getEmptyVocab();
    }

    saveVocabulary(): void {
        if (this.editMode) {
            this.apiService.updateVocabulary(this.currentVocab.id, this.currentVocab).subscribe({
                next: () => {
                    this.loadVocabulary();
                    this.closeForm();
                }
            });
        } else {
            this.apiService.createVocabulary(this.currentVocab).subscribe({
                next: () => {
                    this.loadVocabulary();
                    this.closeForm();
                }
            });
        }
    }

    deleteVocabulary(id: number): void {
        if (confirm('Are you sure you want to delete this vocabulary?')) {
            this.apiService.deleteVocabulary(id).subscribe({
                next: () => {
                    this.loadVocabulary();
                }
            });
        }
    }

    goToDashboard(): void {
        this.router.navigate(['/dashboard']);
    }
}
