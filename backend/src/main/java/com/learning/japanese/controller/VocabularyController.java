package com.learning.japanese.controller;

import com.learning.japanese.dto.response.ApiResponse;
import com.learning.japanese.model.Vocabulary;
import com.learning.japanese.service.VocabularyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/vocabulary")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class VocabularyController {

    private final VocabularyService vocabularyService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<Vocabulary>>> getAllVocabulary(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Vocabulary> vocabularyPage = vocabularyService.getAllVocabulary(pageable);
        return ResponseEntity.ok(ApiResponse.success(vocabularyPage));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Vocabulary>> getVocabularyById(@PathVariable Long id) {
        Vocabulary vocabulary = vocabularyService.getVocabularyById(id);
        return ResponseEntity.ok(ApiResponse.success(vocabulary));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Vocabulary>> createVocabulary(
            @RequestBody Vocabulary vocabulary) {
        Vocabulary created = vocabularyService.createVocabulary(vocabulary);
        return ResponseEntity.ok(ApiResponse.success("Vocabulary created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Vocabulary>> updateVocabulary(
            @PathVariable Long id,
            @RequestBody Vocabulary vocabulary) {
        Vocabulary updated = vocabularyService.updateVocabulary(id, vocabulary);
        return ResponseEntity.ok(ApiResponse.success("Vocabulary updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteVocabulary(@PathVariable Long id) {
        vocabularyService.deleteVocabulary(id);
        return ResponseEntity.ok(ApiResponse.success("Vocabulary deleted successfully", null));
    }

    @GetMapping("/level/{level}")
    public ResponseEntity<ApiResponse<Page<Vocabulary>>> getVocabularyByLevel(
            @PathVariable String level,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Vocabulary> vocabularyPage = vocabularyService.getVocabularyByLevel(level, pageable);
        return ResponseEntity.ok(ApiResponse.success(vocabularyPage));
    }
}
