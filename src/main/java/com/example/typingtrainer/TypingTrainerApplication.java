package com.example.typingtrainer;

import com.example.typingtrainer.service.WordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TypingTrainerApplication implements CommandLineRunner {

    @Autowired
    private WordService wordService;

    public static void main(String[] args) {
        SpringApplication.run(TypingTrainerApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        wordService.initializeDictionary();
    }
}
