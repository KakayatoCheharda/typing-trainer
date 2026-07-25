package com.example.typingtrainer.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sessions_stats")
public class SessionStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String language;

    @Column(nullable = false)
    private String difficulty;

    @Column(nullable = false)
    private Integer wordsCount;

    @Column(nullable = false)
    private Integer errorsCount;

    @Column(nullable = false)
    private Integer totalCharacters;

    @Column(nullable = false)
    private Long timeSeconds;

    @Column(nullable = false)
    private Double accuracy;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public SessionStat() {}

    public SessionStat(String language, String difficulty, Integer wordsCount,
                       Integer errorsCount, Integer totalCharacters,
                       Long timeSeconds, Double accuracy) {
        this.language = language;
        this.difficulty = difficulty;
        this.wordsCount = wordsCount;
        this.errorsCount = errorsCount;
        this.totalCharacters = totalCharacters;
        this.timeSeconds = timeSeconds;
        this.accuracy = accuracy;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getLanguage() { return language; }

    public void setLanguage(String language) { this.language = language; }

    public String getDifficulty() { return difficulty; }

    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public Integer getWordsCount() { return wordsCount; }

    public void setWordsCount(Integer wordsCount) { this.wordsCount = wordsCount; }

    public Integer getErrorsCount() { return errorsCount; }

    public void setErrorsCount(Integer errorsCount) { this.errorsCount = errorsCount; }

    public Integer getTotalCharacters() { return totalCharacters; }

    public void setTotalCharacters(Integer totalCharacters) { this.totalCharacters = totalCharacters; }

    public Long getTimeSeconds() { return timeSeconds; }

    public void setTimeSeconds(Long timeSeconds) { this.timeSeconds = timeSeconds; }

    public Double getAccuracy() { return accuracy; }

    public void setAccuracy(Double accuracy) { this.accuracy = accuracy; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}