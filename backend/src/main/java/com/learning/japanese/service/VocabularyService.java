package com.learning.japanese.service;

import com.learning.japanese.model.Vocabulary;
import com.learning.japanese.repository.VocabularyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VocabularyService {

    private final VocabularyRepository vocabularyRepository;

    public Page<Vocabulary> getAllVocabulary(Pageable pageable) {
        return vocabularyRepository.findAll(pageable);
    }

    public Vocabulary getVocabularyById(Long id) {
        return vocabularyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vocabulary not found with id: " + id));
    }

    @Transactional
    public Vocabulary createVocabulary(Vocabulary vocabulary) {
        return vocabularyRepository.save(vocabulary);
    }

    @Transactional
    public Vocabulary updateVocabulary(Long id, Vocabulary vocabularyDetails) {
        Vocabulary vocabulary = getVocabularyById(id);

        vocabulary.setKanji(vocabularyDetails.getKanji());
        vocabulary.setFurigana(vocabularyDetails.getFurigana());
        vocabulary.setMeaning(vocabularyDetails.getMeaning());
        vocabulary.setExampleSentence(vocabularyDetails.getExampleSentence());
        vocabulary.setAudioUrl(vocabularyDetails.getAudioUrl());
        vocabulary.setLevelId(vocabularyDetails.getLevelId());
        vocabulary.setTopic(vocabularyDetails.getTopic());

        return vocabularyRepository.save(vocabulary);
    }

    @Transactional
    public void deleteVocabulary(Long id) {
        Vocabulary vocabulary = getVocabularyById(id);
        vocabularyRepository.delete(vocabulary);
    }

    public Page<Vocabulary> getVocabularyByLevel(String level, Pageable pageable) {
        return vocabularyRepository.findByLevelId(level, pageable);
    }
}
