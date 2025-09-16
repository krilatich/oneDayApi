# Daily Content API

API для приложения "День за днем", которое показывает пользователю ежедневно:
- 1 фильм (название, фото, короткое описание, оценка, год выпуска)
- 1 книгу (название, автор, короткое описание)
- 1 цитату известного человека (цитата, автор)
- 1 слово на английском с переводом и транскрипцией

## Технологии

- **Ktor** - веб-фреймворк для Kotlin
- **Exposed** - ORM для работы с базой данных
- **H2** - встроенная база данных (для разработки)
- **Kotlinx Serialization** - сериализация JSON

## Запуск приложения

```bash
./gradlew run
```

Приложение будет доступно по адресу: http://localhost:8080

## API Endpoints

### Пользовательские endpoints

#### GET /api/daily
Получить дневной контент для указанной даты или текущей даты.

**Параметры запроса:**
- `date` (опционально) - дата в формате YYYY-MM-DD

**Пример запроса:**
```
GET /api/daily
GET /api/daily?date=2024-01-15
```

**Пример ответа:**
```json
{
  "movie": {
    "id": 1,
    "title": "The Shawshank Redemption",
    "description": "Two imprisoned men bond over a number of years...",
    "rating": 9.3,
    "year": 1994,
    "imageUrl": "https://example.com/shawshank.jpg",
    "date": "2024-01-15"
  },
  "book": {
    "id": 1,
    "title": "1984",
    "author": "George Orwell",
    "description": "A dystopian social science fiction novel...",
    "date": "2024-01-15"
  },
  "quote": {
    "id": 1,
    "text": "The only way to do great work is to love what you do.",
    "author": "Steve Jobs",
    "date": "2024-01-15"
  },
  "word": {
    "id": 1,
    "english": "Serendipity",
    "translation": "Случайное счастливое открытие",
    "transcription": "/ˌserənˈdipədē/",
    "date": "2024-01-15"
  },
  "date": "2024-01-15"
}
```

#### GET /api/daily/range
Получить список дневного контента за диапазон дат. В ответ попадают только те дни, где есть все 4 сущности (фильм, книга, цитата, слово).

**Параметры запроса:**
- `start` - начальная дата в формате YYYY-MM-DD
- `end` - конечная дата в формате YYYY-MM-DD (должна быть не раньше `start`)

**Пример запроса:**
```
GET /api/daily/range?start=2025-09-16&end=2025-09-18
```

**Пример ответа (фрагмент):**
```json
[
  {
    "movie": { "title": "The Shawshank Redemption", ... },
    "book": { "title": "1984", ... },
    "quote": { "text": "The only way to do great work...", ... },
    "word": { "english": "Serendipity", ... },
    "date": "2025-09-16"
  },
  {
    "movie": { "title": "The Godfather", ... },
    "book": { "title": "To Kill a Mockingbird", ... },
    "quote": { "text": "Innovation distinguishes...", ... },
    "word": { "english": "Ephemeral", ... },
    "date": "2025-09-17"
  }
]
```

### Админские endpoints

#### POST /api/admin/weekly
Добавить контент на неделю (7 фильмов, 7 книг, 7 цитат, 7 слов).

**Тело запроса:**
```json
{
  "content": {
    "movies": [
      {
        "title": "Movie Title",
        "description": "Movie description",
        "rating": 8.5,
        "year": 2023,
        "imageUrl": "https://example.com/movie.jpg",
        "date": "2024-01-15"
      }
    ],
    "books": [
      {
        "title": "Book Title",
        "author": "Author Name",
        "description": "Book description",
        "date": "2024-01-15"
      }
    ],
    "quotes": [
      {
        "text": "Quote text",
        "author": "Quote author",
        "date": "2024-01-15"
      }
    ],
    "words": [
      {
        "english": "English word",
        "translation": "Translation",
        "transcription": "/transcription/",
        "date": "2024-01-15"
      }
    ]
  },
  "startDate": "2024-01-15"
}
```

#### POST /api/admin/movie
Добавить один фильм.

#### POST /api/admin/book
Добавить одну книгу.

#### POST /api/admin/quote
Добавить одну цитату.

#### POST /api/admin/word
Добавить одно слово.

#### PUT /api/admin/daily
Заменить весь контент (фильм, книга, цитата, слово) на указанную дату. Если записи на эту дату уже были, они перезаписываются.

**Тело запроса:**
```json
{
  "date": "2025-09-20",
  "movie": {
    "title": "New",
    "description": "...",
    "rating": 8.8,
    "year": 2024,
    "imageUrl": "https://example.com/m.jpg",
    "date": "2025-09-20"
  },
  "book": {
    "title": "New Book",
    "author": "Author",
    "description": "...",
    "date": "2025-09-20"
  },
  "quote": {
    "text": "New quote",
    "author": "Famous",
    "date": "2025-09-20"
  },
  "word": {
    "english": "Novel",
    "translation": "роман",
    "transcription": "/ˈnɒv(ə)l/",
    "date": "2025-09-20"
  }
}
```

#### PUT /api/admin/movie | /book | /quote | /word
Заменить соответствующую сущность на указанную дату (апсерт по дате: старая запись на дату удаляется и создаётся новая).

**Пример:**
```json
{
  "title": "Only Movie",
  "description": "...",
  "rating": 9.0,
  "year": 2023,
  "imageUrl": "https://example.com/m2.jpg",
  "date": "2025-09-21"
}
```

## Структура проекта

```
src/main/kotlin/
├── Application.kt              # Главный файл приложения
├── Routing.kt                  # Маршруты API
├── models/
│   └── DataModels.kt          # Модели данных
├── database/
│   ├── DatabaseConfig.kt      # Конфигурация базы данных
│   └── DatabaseSchema.kt      # Схемы таблиц
├── services/
│   └── ContentService.kt      # Сервис для работы с контентом
└── data/
    └── TestDataGenerator.kt   # Генератор тестовых данных
```

## База данных

Приложение использует H2 базу данных в памяти для разработки. При запуске автоматически создаются таблицы и добавляются тестовые данные на 30 дней.

Для продакшена рекомендуется использовать PostgreSQL. Для этого нужно изменить конфигурацию в `DatabaseConfig.kt`.

This project was created using the [Ktor Project Generator](https://start.ktor.io).

Here are some useful links to get you started:

- [Ktor Documentation](https://ktor.io/docs/home.html)
- [Ktor GitHub page](https://github.com/ktorio/ktor)
- The [Ktor Slack chat](https://app.slack.com/client/T09229ZC6/C0A974TJ9). You'll need to [request an invite](https://surveys.jetbrains.com/s3/kotlin-slack-sign-up) to join.

## Features

Here's a list of features included in this project:

| Name                                               | Description                                                 |
| ----------------------------------------------------|------------------------------------------------------------- |
| [Routing](https://start.ktor.io/p/routing-default) | Allows to define structured routes and associated handlers. |

## Building & Running

To build or run the project, use one of the following tasks:

| Task                          | Description                                                          |
| -------------------------------|---------------------------------------------------------------------- |
| `./gradlew test`              | Run the tests                                                        |
| `./gradlew build`             | Build everything                                                     |
| `buildFatJar`                 | Build an executable JAR of the server with all dependencies included |
| `buildImage`                  | Build the docker image to use with the fat JAR                       |
| `publishImageToLocalRegistry` | Publish the docker image locally                                     |
| `run`                         | Run the server                                                       |
| `runDocker`                   | Run using the local docker image                                     |

If the server starts successfully, you'll see the following output:

```
2024-12-04 14:32:45.584 [main] INFO  Application - Application started in 0.303 seconds.
2024-12-04 14:32:45.682 [main] INFO  Application - Responding at http://0.0.0.0:8080
```

