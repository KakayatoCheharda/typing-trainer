package com.example.typingtrainer.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "words")
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String text;

    @Column(nullable = false)
    private String language;

    @Column(name = "difficulty_level")
    private Integer difficulty;

    public Word() {}

    public Word(String text, String language, Integer difficulty) {
        this.text = text;
        this.language = language;
        this.difficulty = difficulty;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }

    public void setText(String text) { this.text = text; }

    public String getLanguage() { return language; }

    public void setLanguage(String language) { this.language = language; }

    public Integer getDifficulty() { return difficulty; }

    public void setDifficulty(Integer difficulty) { this.difficulty = difficulty; }
}