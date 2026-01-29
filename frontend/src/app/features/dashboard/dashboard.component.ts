import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { ApiService } from '../../core/services/api.service';
import { DashboardData } from '../../core/models/interfaces';

@Component({
    selector: 'app-dashboard',
    standalone: true,
    imports: [CommonModule, RouterLink],
    templateUrl: './dashboard.component.html',
    styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {
    dashboardData: DashboardData | null = null;
    dueCount: number = 0;
    masteredCount: number = 0;
    loading: boolean = true;
    isAdmin: boolean = false;

    constructor(
        private authService: AuthService,
        private apiService: ApiService,
        private router: Router
    ) {
        this.isAdmin = this.authService.isAdmin();
    }

    ngOnInit(): void {
        this.loadDashboardData();
    }

    loadDashboardData(): void {
        this.apiService.getDashboard().subscribe({
            next: (response) => {
                if (response.success) {
                    this.dashboardData = response.data;
                }
            },
            error: () => {
                this.loading = false;
            }
        });

        this.apiService.getDueCount().subscribe({
            next: (response) => {
                if (response.success) {
                    this.dueCount = response.data;
                }
            }
        });

        this.apiService.getMasteredCount().subscribe({
            next: (response) => {
                if (response.success) {
                    this.masteredCount = response.data;
                    this.loading = false;
                }
            }
        });
    }

    startLearning(): void {
        this.router.navigate(['/flashcards']);
    }

    logout(): void {
        this.authService.logout();
    }
}
