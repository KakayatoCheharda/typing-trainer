-- Создание таблицы слов
CREATE TABLE IF NOT EXISTS words (
                                     id BIGSERIAL PRIMARY KEY,
                                     text VARCHAR(255) NOT NULL,
    language VARCHAR(50) NOT NULL,
    difficulty_level INTEGER
    );

-- Создание таблицы статистики
CREATE TABLE IF NOT EXISTS sessions_stats (
                                              id BIGSERIAL PRIMARY KEY,
                                              language VARCHAR(50) NOT NULL,
    difficulty VARCHAR(20) DEFAULT 'all',
    words_count INTEGER NOT NULL,
    errors_count INTEGER NOT NULL,
    total_characters INTEGER NOT NULL,
    time_seconds BIGINT NOT NULL,
    accuracy DOUBLE PRECISION NOT NULL,
    created_at TIMESTAMP NOT NULL
    );
