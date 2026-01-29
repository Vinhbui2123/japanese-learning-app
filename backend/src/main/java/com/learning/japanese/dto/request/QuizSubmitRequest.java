package com.learning.japanese.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuizSubmitRequest {

    @NotNull
    private List<QuizAnswerRequest> answers;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class QuizAnswerRequest {
        private Long vocabularyId;
        private String userAnswer;
    }
}
