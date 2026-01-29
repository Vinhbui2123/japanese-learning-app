package com.learning.japanese.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuizQuestionDTO {
    private Long vocabularyId;
    private String questionType; // KANJI_TO_MEANING, MEANING_TO_KANJI
    private String question;
    private String correctAnswer;
    private List<String> options; // 4 options for multiple choice
    private String levelId;
}
