package com.learning.japanese.service;

import com.learning.japanese.dto.request.QuizSubmitRequest;
import com.learning.japanese.dto.response.QuizQuestionDTO;
import com.learning.japanese.dto.response.QuizResultResponse;
import com.learning.japanese.model.QuizAttempt;
import com.learning.japanese.model.User;
import com.learning.japanese.model.Vocabulary;
import com.learning.japanese.repository.QuizAttemptRepository;
import com.learning.japanese.repository.UserRepository;
import com.learning.japanese.repository.VocabularyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final VocabularyRepository vocabularyRepository;
    private final QuizAttemptRepository quizAttemptRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<QuizQuestionDTO> generateQuizQuestions(String level, int count) {
        List<Vocabulary> vocabularies;

        if (level != null && !level.isEmpty()) {
            vocabularies = vocabularyRepository.findByLevelId(level);
        } else {
            vocabularies = vocabularyRepository.findAll();
        }

        if (vocabularies.isEmpty()) {
            return Collections.emptyList();
        }

        // Shuffle and limit
        Collections.shuffle(vocabularies);
        List<Vocabulary> selectedVocabs = vocabularies.stream()
                .limit(count)
                .collect(Collectors.toList());

        List<QuizQuestionDTO> questions = new ArrayList<>();
        Random random = new Random();

        for (Vocabulary vocab : selectedVocabs) {
            // Randomly choose question type
            boolean kanjiToMeaning = random.nextBoolean();

            QuizQuestionDTO question = QuizQuestionDTO.builder()
                    .vocabularyId(vocab.getId())
                    .questionType(kanjiToMeaning ? "KANJI_TO_MEANING" : "MEANING_TO_KANJI")
                    .question(kanjiToMeaning
                            ? "What is the meaning of: " + vocab.getKanji() + " (" + vocab.getFurigana() + ")?"
                            : "What is the kanji for: " + vocab.getMeaning() + "?")
                    .correctAnswer(kanjiToMeaning ? vocab.getMeaning() : vocab.getKanji())
                    .options(generateOptions(vocab, vocabularies, kanjiToMeaning))
                    .levelId(vocab.getLevelId())
                    .build();

            questions.add(question);
        }

        return questions;
    }

    private List<String> generateOptions(Vocabulary correctVocab, List<Vocabulary> allVocabs, boolean kanjiToMeaning) {
        List<String> options = new ArrayList<>();
        String correctAnswer = kanjiToMeaning ? correctVocab.getMeaning() : correctVocab.getKanji();
        options.add(correctAnswer);

        // Get distinct wrong answers
        List<String> wrongAnswers = allVocabs.stream()
                .filter(v -> !v.getId().equals(correctVocab.getId()))
                .map(v -> kanjiToMeaning ? v.getMeaning() : v.getKanji())
                .distinct()
                .collect(Collectors.toList());

        Collections.shuffle(wrongAnswers);

        // Add up to 3 wrong answers
        for (int i = 0; i < Math.min(3, wrongAnswers.size()); i++) {
            options.add(wrongAnswers.get(i));
        }

        // Shuffle options
        Collections.shuffle(options);
        return options;
    }

    @Transactional
    public QuizResultResponse submitQuiz(QuizSubmitRequest request) {
        User user = getCurrentUser();

        int totalQuestions = request.getAnswers().size();
        int correctAnswers = 0;

        for (QuizSubmitRequest.QuizAnswerRequest answer : request.getAnswers()) {
            Vocabulary vocab = vocabularyRepository.findById(answer.getVocabularyId())
                    .orElse(null);

            if (vocab != null) {
                // Check if answer matches meaning or kanji (case insensitive)
                String userAnswer = answer.getUserAnswer().trim().toLowerCase();
                if (vocab.getMeaning().toLowerCase().contains(userAnswer) ||
                        vocab.getKanji().equals(answer.getUserAnswer().trim())) {
                    correctAnswers++;
                }
            }
        }

        // Calculate score as percentage
        BigDecimal score = BigDecimal.valueOf(correctAnswers)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(totalQuestions), 2, RoundingMode.HALF_UP);

        // Save quiz attempt
        QuizAttempt attempt = QuizAttempt.builder()
                .user(user)
                .totalQuestions(totalQuestions)
                .correctAnswers(correctAnswers)
                .score(score)
                .build();
        quizAttemptRepository.save(attempt);

        // Generate message based on score
        String message;
        if (score.compareTo(BigDecimal.valueOf(90)) >= 0) {
            message = "Excellent! Outstanding performance! 🌟";
        } else if (score.compareTo(BigDecimal.valueOf(70)) >= 0) {
            message = "Great job! Keep it up! 🎉";
        } else if (score.compareTo(BigDecimal.valueOf(50)) >= 0) {
            message = "Good effort! Practice makes perfect! 💪";
        } else {
            message = "Keep studying! You'll improve! 📚";
        }

        return QuizResultResponse.builder()
                .totalQuestions(totalQuestions)
                .correctAnswers(correctAnswers)
                .score(score)
                .message(message)
                .build();
    }

    public List<QuizAttempt> getQuizHistory() {
        User user = getCurrentUser();
        return quizAttemptRepository.findByUserIdOrderByCompletedAtDesc(user.getId());
    }
}
