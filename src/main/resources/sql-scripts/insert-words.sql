-- ВСТАВКА СЛОВ ДЛЯ КЛАВИАТУРНОГО ТРЕНАЖЕРА

-- Для выполнения скрипта используй:
-- psql -U postgres -d typing_trainer -f insert_words.sql
-- или выполни в pgAdmin Query Tool

-- Очищаем таблицу перед вставкой (опционально)
-- TRUNCATE TABLE words RESTART IDENTITY;

-- РУССКИЕ СЛОВА

-- Уровень 1 (легкие слова)
INSERT INTO words (text, language, difficulty_level) VALUES
                                                         ('кот', 'russian', 1),
                                                         ('дом', 'russian', 1),
                                                         ('мир', 'russian', 1),
                                                         ('лес', 'russian', 1),
                                                         ('сад', 'russian', 1),
                                                         ('день', 'russian', 1),
                                                         ('ночь', 'russian', 1),
                                                         ('вода', 'russian', 1),
                                                         ('огонь', 'russian', 1),
                                                         ('земля', 'russian', 1),
                                                         ('луч', 'russian', 1),
                                                         ('сон', 'russian', 1),
                                                         ('год', 'russian', 1),
                                                         ('путь', 'russian', 1),
                                                         ('меч', 'russian', 1);

-- Уровень 2 (средние слова)
INSERT INTO words (text, language, difficulty_level) VALUES
                                                         ('привет', 'russian', 2),
                                                         ('солнце', 'russian', 2),
                                                         ('звезда', 'russian', 2),
                                                         ('радость', 'russian', 2),
                                                         ('счастье', 'russian', 2),
                                                         ('дружба', 'russian', 2),
                                                         ('работа', 'russian', 2),
                                                         ('учитель', 'russian', 2),
                                                         ('компьютер', 'russian', 2),
                                                         ('интернет', 'russian', 2),
                                                         ('программа', 'russian', 2),
                                                         ('разработка', 'russian', 2),
                                                         ('документ', 'russian', 2),
                                                         ('информация', 'russian', 2),
                                                         ('технология', 'russian', 2),
                                                         ('делать', 'russian', 2),
                                                         ('работать', 'russian', 2),
                                                         ('учиться', 'russian', 2),
                                                         ('читать', 'russian', 2),
                                                         ('писать', 'russian', 2),
                                                         ('думать', 'russian', 2),
                                                         ('понимать', 'russian', 2),
                                                         ('хороший', 'russian', 2),
                                                         ('отличный', 'russian', 2),
                                                         ('быстрый', 'russian', 2),
                                                         ('умный', 'russian', 2),
                                                         ('красивый', 'russian', 2),
                                                         ('добрый', 'russian', 2),
                                                         ('светлый', 'russian', 2),
                                                         ('новый', 'russian', 2),
                                                         ('первый', 'russian', 2),
                                                         ('большой', 'russian', 2),
                                                         ('маленький', 'russian', 2),
                                                         ('важный', 'russian', 2),
                                                         ('интересный', 'russian', 3),
                                                         ('удивительный', 'russian', 3);

-- Уровень 3 (сложные слова)
INSERT INTO words (text, language, difficulty_level) VALUES
                                                         ('программирование', 'russian', 3),
                                                         ('администрирование', 'russian', 3),
                                                         ('конфигурация', 'russian', 3),
                                                         ('сертификация', 'russian', 3),
                                                         ('квалификация', 'russian', 3),
                                                         ('виртуализация', 'russian', 3),
                                                         ('автоматизация', 'russian', 3),
                                                         ('инфраструктура', 'russian', 3),
                                                         ('коммуникация', 'russian', 3),
                                                         ('документация', 'russian', 3),
                                                         ('спецификация', 'russian', 3),
                                                         ('тестирование', 'russian', 3),
                                                         ('оптимизация', 'russian', 3),
                                                         ('взаимодействие', 'russian', 3),
                                                         ('усовершенствование', 'russian', 3),
                                                         ('развиваться', 'russian', 3),
                                                         ('инвестиция', 'russian', 3),
                                                         ('организация', 'russian', 3),
                                                         ('реализация', 'russian', 3),
                                                         ('интеграция', 'russian', 3);

-- АНГЛИЙСКИЕ СЛОВА

-- Уровень 1 (легкие слова)
INSERT INTO words (text, language, difficulty_level) VALUES
                                                         ('cat', 'english', 1),
                                                         ('dog', 'english', 1),
                                                         ('sun', 'english', 1),
                                                         ('sky', 'english', 1),
                                                         ('tree', 'english', 1),
                                                         ('bird', 'english', 1),
                                                         ('fish', 'english', 1),
                                                         ('book', 'english', 1),
                                                         ('pen', 'english', 1),
                                                         ('car', 'english', 1),
                                                         ('house', 'english', 1),
                                                         ('road', 'english', 1),
                                                         ('word', 'english', 1),
                                                         ('code', 'english', 1),
                                                         ('data', 'english', 1),
                                                         ('good', 'english', 1),
                                                         ('great', 'english', 1),
                                                         ('fast', 'english', 1),
                                                         ('smart', 'english', 1),
                                                         ('nice', 'english', 1),
                                                         ('big', 'english', 1),
                                                         ('new', 'english', 1),
                                                         ('old', 'english', 1),
                                                         ('man', 'english', 1),
                                                         ('woman', 'english', 1);

-- Уровень 2 (средние слова)
INSERT INTO words (text, language, difficulty_level) VALUES
                                                         ('hello', 'english', 2),
                                                         ('world', 'english', 2),
                                                         ('java', 'english', 2),
                                                         ('python', 'english', 2),
                                                         ('spring', 'english', 2),
                                                         ('program', 'english', 2),
                                                         ('developer', 'english', 2),
                                                         ('software', 'english', 2),
                                                         ('hardware', 'english', 2),
                                                         ('database', 'english', 2),
                                                         ('network', 'english', 2),
                                                         ('internet', 'english', 2),
                                                         ('browser', 'english', 2),
                                                         ('application', 'english', 2),
                                                         ('function', 'english', 2),
                                                         ('variable', 'english', 2),
                                                         ('method', 'english', 2),
                                                         ('class', 'english', 2),
                                                         ('object', 'english', 2),
                                                         ('work', 'english', 2),
                                                         ('study', 'english', 2),
                                                         ('read', 'english', 2),
                                                         ('write', 'english', 2),
                                                         ('think', 'english', 2),
                                                         ('understand', 'english', 2),
                                                         ('develop', 'english', 2),
                                                         ('improve', 'english', 2),
                                                         ('beautiful', 'english', 2),
                                                         ('interesting', 'english', 2),
                                                         ('amazing', 'english', 3),
                                                         ('wonderful', 'english', 3);

-- Уровень 3 (сложные слова)
INSERT INTO words (text, language, difficulty_level) VALUES
                                                         ('programming', 'english', 3),
                                                         ('development', 'english', 3),
                                                         ('architecture', 'english', 3),
                                                         ('infrastructure', 'english', 3),
                                                         ('configuration', 'english', 3),
                                                         ('documentation', 'english', 3),
                                                         ('certification', 'english', 3),
                                                         ('qualification', 'english', 3),
                                                         ('virtualization', 'english', 3),
                                                         ('automation', 'english', 3),
                                                         ('communication', 'english', 3),
                                                         ('optimization', 'english', 3),
                                                         ('implementation', 'english', 3),
                                                         ('authentication', 'english', 3),
                                                         ('authorization', 'english', 3),
                                                         ('troubleshooting', 'english', 3),
                                                         ('collaboration', 'english', 3),
                                                         ('responsibility', 'english', 3),
                                                         ('sustainability', 'english', 3),
                                                         ('reliability', 'english', 3),
                                                         ('transformation', 'english', 3),
                                                         ('investigation', 'english', 3),
                                                         ('recommendation', 'english', 3),
                                                         ('opportunity', 'english', 3);
