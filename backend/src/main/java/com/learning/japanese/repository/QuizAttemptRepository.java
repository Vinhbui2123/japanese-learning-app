package com.learning.japanese.repository;

import com.learning.japanese.model.QuizAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface    QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {

    List<QuizAttempt> findByUserIdOrderByCompletedAtDesc(Long userId);

    @Query("SELECT qa FROM QuizAttempt qa WHERE qa.user.id = :userId " +
            "AND qa.completedAt BETWEEN :startDate AND :endDate")
    List<QuizAttempt> findByUserIdAndDateRange(@Param("userId") Long userId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);
}
