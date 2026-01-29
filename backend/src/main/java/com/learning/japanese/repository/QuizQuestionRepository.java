package com.learning.japanese.repository;

import com.learning.japanese.model.QuizQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizQuestionRepository extends JpaRepository<QuizQuestion, Long> {

        List<QuizQuestion> findByVocabularyId(Long vocabularyId);

        @Query("SELECT qq FROM QuizQuestion qq JOIN qq.vocabulary v " +
                        "WHERE v.levelId = :level ORDER BY RAND()")
        List<QuizQuestion> findRandomByLevel(@Param("level") String level);
}
