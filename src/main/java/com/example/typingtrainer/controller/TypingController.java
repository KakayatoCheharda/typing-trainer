package com.example.typingtrainer.controller;

import com.example.typingtrainer.entity.SessionStat;
import com.example.typingtrainer.entity.Word;
import com.example.typingtrainer.service.WordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

@Controller
public class TypingController {

    @Autowired
    private WordService wordService;

    @GetMapping("/")
    public String home(Model model) {
        List<SessionStat> allStats = wordService.getAllStats();

        long totalSessions = allStats.size();
        double averageAccuracy = allStats.stream()
                .mapToDouble(SessionStat::getAccuracy)
                .average()
                .orElse(0);
        int totalWordsTyped = allStats.stream()
                .mapToInt(SessionStat::getWordsCount)
                .sum();

        model.addAttribute("totalSessions", totalSessions);
        model.addAttribute("averageAccuracy", Math.round(averageAccuracy * 10) / 10.0);
        model.addAttribute("totalWordsTyped", totalWordsTyped);
        model.addAttribute("bestAccuracy", wordService.getBestAccuracy() != null ?
                Math.round(wordService.getBestAccuracy() * 10) / 10.0 : 0);

        return "home";
    }

    @GetMapping("/train")
    public String trainingPage(Model model,
                               @RequestParam(required = false, defaultValue = "russian") String language,
                               @RequestParam(required = false, defaultValue = "all") String difficulty) {

        List<Word> words;
        String difficultyName = "";

        switch (difficulty) {
            case "easy":
                words = wordService.getWordsByLanguageAndMaxDifficulty(language, 1);
                difficultyName = "Легкий";
                break;
            case "medium":
                words = wordService.getWordsByLanguageAndDifficulty(language, 2);
                difficultyName = "Средний";
                break;
            case "hard":
                words = wordService.getWordsByLanguageAndMinDifficulty(language, 3);
                difficultyName = "Сложный";
                break;
            case "all":
            default:
                words = wordService.getWordsByLanguage(language);
                difficultyName = "Полный";
                break;
        }

        List<String> wordTexts = words.stream()
                .map(Word::getText)
                .collect(Collectors.toList());

        model.addAttribute("currentLanguage", language);
        model.addAttribute("currentDifficulty", difficulty);
        model.addAttribute("difficultyName", difficultyName);
        model.addAttribute("languageName", language.equals("russian") ? "Русский" : "English");
        model.addAttribute("wordsList", wordTexts);
        model.addAttribute("wordsCount", wordTexts.size());

        return "train";
    }

    @GetMapping("/api/words")
    @ResponseBody
    public List<String> getWords(
            @RequestParam(required = false, defaultValue = "russian") String language,
            @RequestParam(required = false, defaultValue = "all") String difficulty) {

        List<Word> words;

        switch (difficulty) {
            case "easy":
                words = wordService.getWordsByLanguageAndMaxDifficulty(language, 1);
                break;
            case "medium":
                words = wordService.getWordsByLanguageAndDifficulty(language, 2);
                break;
            case "hard":
                words = wordService.getWordsByLanguageAndMinDifficulty(language, 3);
                break;
            case "all":
            default:
                words = wordService.getWordsByLanguage(language);
                break;
        }

        return words.stream()
                .map(Word::getText)
                .collect(Collectors.toList());
    }

    @PostMapping("/api/save-stats")
    @ResponseBody
    public Map<String, String> saveStats(@RequestBody Map<String, Object> stats) {
        Map<String, String> response = new HashMap<>();

        try {
            String language = (String) stats.get("language");
            String difficulty = (String) stats.get("difficulty");  // НОВОЕ поле
            Integer wordsCount = (Integer) stats.get("wordsCount");
            Integer errorsCount = (Integer) stats.get("errorsCount");
            Integer totalCharacters = (Integer) stats.get("totalCharacters");
            Long timeSeconds = ((Number) stats.get("timeSeconds")).longValue();

            wordService.saveSessionStat(language, difficulty, wordsCount, errorsCount,
                    totalCharacters, timeSeconds);

            response.put("status", "success");
            response.put("message", "Статистика сохранена");
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Ошибка сохранения: " + e.getMessage());
        }

        return response;
    }

    @GetMapping("/api/stats")
    @ResponseBody
    public Map<String, Object> getStats(@RequestParam(required = false) String language) {
        Map<String, Object> response = new HashMap<>();

        List<SessionStat> stats;
        if (language != null && !language.isEmpty()) {
            stats = wordService.getAllStats().stream()
                    .filter(s -> s.getLanguage().equals(language))
                    .collect(Collectors.toList());
        } else {
            stats = wordService.getAllStats();
        }

        response.put("stats", stats);
        response.put("bestAccuracy", wordService.getBestAccuracy());
        response.put("totalSessions", stats.size());

        return response;
    }

    @GetMapping("/api/stats/language/{language}")
    @ResponseBody
    public Map<String, Object> getStatsByLanguage(@PathVariable String language) {
        Map<String, Object> response = new HashMap<>();

        List<SessionStat> stats = wordService.getAllStats().stream()
                .filter(s -> s.getLanguage().equals(language))
                .collect(Collectors.toList());

        double averageAccuracy = stats.stream()
                .mapToDouble(SessionStat::getAccuracy)
                .average()
                .orElse(0);

        int totalWords = stats.stream()
                .mapToInt(SessionStat::getWordsCount)
                .sum();

        int totalSessions = stats.size();
        double bestAccuracy = stats.stream()
                .mapToDouble(SessionStat::getAccuracy)
                .max()
                .orElse(0);

        response.put("stats", stats);
        response.put("averageAccuracy", averageAccuracy);
        response.put("totalWords", totalWords);
        response.put("totalSessions", totalSessions);
        response.put("bestAccuracy", bestAccuracy);

        return response;
    }
}