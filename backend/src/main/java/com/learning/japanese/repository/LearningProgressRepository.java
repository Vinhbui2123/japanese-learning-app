package com.learning.japanese.repository;

import com.learning.japanese.model.LearningProgress;
import com.learning.japanese.model.LearningProgress.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface LearningProgressRepository extends JpaRepository<LearningProgress, Long> {

    Optional<LearningProgress> findByUserIdAndVocabularyId(Long userId, Long vocabularyId);

    @Query("SELECT lp FROM LearningProgress lp WHERE lp.user.id = :userId " +
            "AND lp.nextReviewDate <= :now ORDER BY lp.nextReviewDate ASC")
    List<LearningProgress> findDueForReview(@Param("userId") Long userId,
            @Param("now") LocalDateTime now);

    @Query("SELECT COUNT(lp) FROM LearningProgress lp WHERE lp.user.id = :userId " +
            "AND lp.status = :status")
    Long countByUserIdAndStatus(@Param("userId") Long userId,
            @Param("status") Status status);

    @Query("SELECT COUNT(lp) FROM LearningProgress lp WHERE lp.user.id = :userId " +
            "AND lp.nextReviewDate <= :now")
    Long countDueForReview(@Param("userId") Long userId,
            @Param("now") LocalDateTime now);
}
