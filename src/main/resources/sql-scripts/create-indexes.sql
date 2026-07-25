-- Создание индексов для ускорения запросов
CREATE INDEX idx_words_language ON words(language);
CREATE INDEX idx_words_difficulty ON words(difficulty_level);
CREATE INDEX idx_stats_language ON sessions_stats(language);
CREATE INDEX idx_stats_created_at ON sessions_stats(created_at);
