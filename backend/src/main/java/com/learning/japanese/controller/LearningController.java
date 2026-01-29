package com.learning.japanese.controller;

import com.learning.japanese.dto.request.ReviewRequest;
import com.learning.japanese.dto.response.ApiResponse;
import com.learning.japanese.model.LearningProgress;
import com.learning.japanese.model.Vocabulary;
import com.learning.japanese.service.LearningService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/learning")
@RequiredArgsConstructor
public class LearningController {

    private final LearningService learningService;

    @GetMapping("/flashcards/due")
    public ResponseEntity<ApiResponse<List<LearningProgress>>> getDueFlashcards() {
        List<LearningProgress> dueCards = learningService.getDueFlashcards();
        return ResponseEntity.ok(ApiResponse.success(dueCards));
    }

    @GetMapping("/new/{count}")
    public ResponseEntity<ApiResponse<List<Vocabulary>>> getNewVocabulary(
            @PathVariable int count) {
        List<Vocabulary> newVocab = learningService.getNewVocabulary(count);
        return ResponseEntity.ok(ApiResponse.success(newVocab));
    }

    @PostMapping("/flashcards/review")
    public ResponseEntity<ApiResponse<LearningProgress>> reviewFlashcard(
            @Valid @RequestBody ReviewRequest request) {
        LearningProgress progress = learningService.reviewFlashcard(request);
        return ResponseEntity.ok(
                ApiResponse.success("Review recorded successfully", progress));
    }

    @GetMapping("/stats/due-count")
    public ResponseEntity<ApiResponse<Long>> getDueCount() {
        Long count = learningService.countDueForReview();
        return ResponseEntity.ok(ApiResponse.success(count));
    }

    @GetMapping("/stats/mastered-count")
    public ResponseEntity<ApiResponse<Long>> getMasteredCount() {
        Long count = learningService.countMastered();
        return ResponseEntity.ok(ApiResponse.success(count));
    }

    @GetMapping("/vocabulary")
    public ResponseEntity<ApiResponse<List<Vocabulary>>> getAllVocabularyForLearning(
            @RequestParam(required = false) String level) {
        List<Vocabulary> vocabulary = learningService.getAllVocabularyForLearning(level);
        return ResponseEntity.ok(ApiResponse.success(vocabulary));
    }
}
