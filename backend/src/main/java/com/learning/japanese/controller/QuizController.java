package com.learning.japanese.controller;

import com.learning.japanese.dto.request.QuizSubmitRequest;
import com.learning.japanese.dto.response.ApiResponse;
import com.learning.japanese.dto.response.QuizQuestionDTO;
import com.learning.japanese.dto.response.QuizResultResponse;
import com.learning.japanese.model.QuizAttempt;
import com.learning.japanese.service.QuizService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @GetMapping("/questions")
    public ResponseEntity<ApiResponse<List<QuizQuestionDTO>>> getQuizQuestions(
            @RequestParam(required = false) String level,
            @RequestParam(defaultValue = "10") int count) {
        List<QuizQuestionDTO> questions = quizService.generateQuizQuestions(level, count);
        return ResponseEntity.ok(ApiResponse.success(questions));
    }

    @PostMapping("/submit")
    public ResponseEntity<ApiResponse<QuizResultResponse>> submitQuiz(
            @Valid @RequestBody QuizSubmitRequest request) {
        QuizResultResponse result = quizService.submitQuiz(request);
        return ResponseEntity.ok(ApiResponse.success("Quiz completed!", result));
    }

    @GetMapping("/history")
    public ResponseEntity<ApiResponse<List<QuizAttempt>>> getQuizHistory() {
        List<QuizAttempt> history = quizService.getQuizHistory();
        return ResponseEntity.ok(ApiResponse.success(history));
    }
}
