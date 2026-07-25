package com.example.typingtrainer.repository;

import com.example.typingtrainer.entity.Word;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WordRepository extends JpaRepository<Word, Long> {

    List<Word> findByLanguage(String language);
    List<Word> findByDifficulty(Integer difficulty);
}
