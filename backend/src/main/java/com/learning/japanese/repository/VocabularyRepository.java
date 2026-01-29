package com.learning.japanese.repository;

import com.learning.japanese.model.Vocabulary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VocabularyRepository extends JpaRepository<Vocabulary, Long> {
    Page<Vocabulary> findByLevelId(String levelId, Pageable pageable);

    List<Vocabulary> findByLevelId(String levelId);

    Page<Vocabulary> findByTopic(String topic, Pageable pageable);

    @Query("SELECT v FROM Vocabulary v WHERE v.levelId = :level ORDER BY RAND()")
    List<Vocabulary> findRandomByLevel(@Param("level") String level, Pageable pageable);
}
