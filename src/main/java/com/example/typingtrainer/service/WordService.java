package com.example.typingtrainer.service;

import com.example.typingtrainer.entity.SessionStat;
import com.example.typingtrainer.entity.Word;
import com.example.typingtrainer.repository.StatRepository;
import com.example.typingtrainer.repository.WordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WordService {

    @Autowired
    private WordRepository wordRepository;
    @Autowired
    private StatRepository statRepository;

    public List<Word> getAllWords() {
        return wordRepository.findAll();
    }

    public List<Word> getWordsByLanguage(String language) {
        return wordRepository.findByLanguage(language);
    }

    public Word saveWord(Word word) {
        return wordRepository.save(word);
    }

    public void initializeDictionary() {
        if (wordRepository.count() > 0) {
            System.out.println("Слова уже есть в базе данных. Количество: " + wordRepository.count());
            return;
        }
    }

    public SessionStat saveSessionStat(String language, String difficulty,
                                       Integer wordsCount, Integer errorsCount,
                                       Integer totalCharacters, Long timeSeconds) {
        Double accuracy = 100.0;
        if (totalCharacters > 0) {
            int correctChars = totalCharacters - errorsCount;
            accuracy = (correctChars * 100.0) / totalCharacters;
        }

        SessionStat stat = new SessionStat(language, difficulty, wordsCount,
                errorsCount, totalCharacters,
                timeSeconds, accuracy);
        return statRepository.save(stat);
    }

    public List<SessionStat> getAllStats() {
        return statRepository.findAll();
    }

    public List<SessionStat> getLastWeekStats() {
        return statRepository.findLastDays(7);
    }

    public Double getBestAccuracy() {
        return statRepository.findBestAccuracy();
    }

    public List<Word> getWordsByLanguageAndDifficulty(String language, Integer difficulty) {
        return wordRepository.findAll().stream()
                .filter(w -> w.getLanguage().equals(language) && w.getDifficulty().equals(difficulty))
                .collect(Collectors.toList());
    }

    public List<Word> getWordsByLanguageAndMaxDifficulty(String language, Integer maxDifficulty) {
        return wordRepository.findAll().stream()
                .filter(w -> w.getLanguage().equals(language) && w.getDifficulty() <= maxDifficulty)
                .collect(Collectors.toList());
    }

    public List<Word> getWordsByLanguageAndMinDifficulty(String language, Integer minDifficulty) {
        return wordRepository.findAll().stream()
                .filter(w -> w.getLanguage().equals(language) && w.getDifficulty() >= minDifficulty)
                .collect(Collectors.toList());
    }
}
