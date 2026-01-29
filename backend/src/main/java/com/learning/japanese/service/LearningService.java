package com.learning.japanese.service;

import com.learning.japanese.dto.request.ReviewRequest;
import com.learning.japanese.model.LearningProgress;
import com.learning.japanese.model.LearningProgress.Status;
import com.learning.japanese.model.User;
import com.learning.japanese.model.Vocabulary;
import com.learning.japanese.repository.LearningProgressRepository;
import com.learning.japanese.repository.UserRepository;
import com.learning.japanese.repository.VocabularyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LearningService {

    private final LearningProgressRepository progressRepository;
    private final VocabularyRepository vocabularyRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<LearningProgress> getDueFlashcards() {
        User user = getCurrentUser();
        return progressRepository.findDueForReview(user.getId(), LocalDateTime.now());
    }

    public List<Vocabulary> getNewVocabulary(int count) {
        return vocabularyRepository.findAll().stream()
                .limit(count)
                .toList();
    }

    @Transactional
    public LearningProgress reviewFlashcard(ReviewRequest request) {
        User user = getCurrentUser();

        LearningProgress progress = progressRepository
                .findByUserIdAndVocabularyId(user.getId(), request.getVocabularyId())
                .orElseGet(() -> createNewProgress(user, request.getVocabularyId()));

        updateProgressWithSRS(progress, request.getQuality());
        updateUserStreak(user);

        return progressRepository.save(progress);
    }

    private LearningProgress createNewProgress(User user, Long vocabularyId) {
        Vocabulary vocabulary = vocabularyRepository.findById(vocabularyId)
                .orElseThrow(() -> new RuntimeException("Vocabulary not found"));

        return LearningProgress.builder()
                .user(user)
                .vocabulary(vocabulary)
                .easeFactor(BigDecimal.valueOf(2.50))
                .intervalDays(1)
                .repetitions(0)
                .status(Status.NEW)
                .nextReviewDate(LocalDateTime.now())
                .build();
    }

    private void updateProgressWithSRS(LearningProgress progress, int quality) {
        // SM-2 Algorithm Implementation
        if (quality >= 3) { // Correct answer (Medium or Easy)
            if (progress.getRepetitions() == 0) {
                progress.setIntervalDays(1); // 1 day
            } else if (progress.getRepetitions() == 1) {
                progress.setIntervalDays(6); // 6 days
            } else {
                double newInterval = progress.getIntervalDays() * progress.getEaseFactor().doubleValue();
                progress.setIntervalDays((int) Math.ceil(newInterval));
            }
            progress.setRepetitions(progress.getRepetitions() + 1);

            if (progress.getRepetitions() >= 5) {
                progress.setStatus(Status.MASTERED);
            } else if (progress.getRepetitions() >= 2) {
                progress.setStatus(Status.REVIEW);
            } else {
                progress.setStatus(Status.LEARNING);
            }
        } else { // Wrong answer (Hard)
            progress.setRepetitions(0);
            progress.setIntervalDays(1);
            progress.setStatus(Status.LEARNING);
        }

        // Update ease factor: EF' = EF + (0.1 - (5 - quality) * (0.08 + (5 - quality) *
        // 0.02))
        double efChange = 0.1 - (5 - quality) * (0.08 + (5 - quality) * 0.02);
        BigDecimal newEF = progress.getEaseFactor().add(BigDecimal.valueOf(efChange));
        progress.setEaseFactor(newEF.max(BigDecimal.valueOf(1.3)));

        // Calculate next review date
        LocalDateTime nextReview = LocalDateTime.now().plusDays(progress.getIntervalDays());
        progress.setNextReviewDate(nextReview);
        progress.setLastReviewedAt(LocalDateTime.now());
    }

    private void updateUserStreak(User user) {
        LocalDate today = LocalDate.now();
        LocalDate lastStudy = user.getLastStudyDate();

        if (lastStudy == null) {
            user.setCurrentStreak(1);
        } else if (lastStudy.equals(today.minusDays(1))) {
            user.setCurrentStreak(user.getCurrentStreak() + 1);
        } else if (!lastStudy.equals(today)) {
            user.setCurrentStreak(1);
        }

        user.setLastStudyDate(today);
        userRepository.save(user);
    }

    public Long countDueForReview() {
        User user = getCurrentUser();
        return progressRepository.countDueForReview(user.getId(), LocalDateTime.now());
    }

    public Long countMastered() {
        User user = getCurrentUser();
        return progressRepository.countByUserIdAndStatus(user.getId(), Status.MASTERED);
    }

    public List<Vocabulary> getAllVocabularyForLearning(String level) {
        if (level != null && !level.isEmpty()) {
            return vocabularyRepository.findByLevelId(level);
        }
        return vocabularyRepository.findAll();
    }
}
