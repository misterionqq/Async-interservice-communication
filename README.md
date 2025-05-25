# ДЗ-2
## Реализованный функционал

Система состоит из трех основных микросервисов:

1.  **File Storing Service:**
    *   **Загрузка файла:** Принимает `.txt` файлы (еще `.rtf`, но на них не тестировал), сохраняет их на диск и записывает метаданные (ID, имя, хеш, путь, размер, тип контента, дата загрузки) в базу данных. Реализована дедупликация по SHA-256 хешу файла: если файл с таким хешем уже существует, новый файл не сохраняется, а возвращается ID существующего.
    *   **Получение файла:** Позволяет скачать ранее загруженный файл по его ID.
    *   **Получение метаданных файла:** Предоставляет JSON с метаданными файла по его ID.

2.  **File Analysis Service:**
    *   **Анализ текстового файла:** Принимает ID файла, запрашивает содержимое файла у `File Storing Service` по HTTP, вычисляет статистику (количество абзацев, слов, символов) и сохраняет результат анализа в свою базу данных. Если анализ для данного файла уже проводился, возвращается сохраненный результат.
    *   **Получение результатов анализа:** Позволяет получить ранее сохраненные результаты анализа по ID файла.
3.  **API Gateway:**
    *   **Маршрутизация запросов:** Служит единой точкой входа для всех клиентских запросов. Перенаправляет запросы к соответствующим микросервисам (`FileStoringService` или `FileAnalysisService`) на основе пути запроса.


## Архитектура системы

Проект построен на принципах микросервисной архитектуры. Каждый сервис является независимым Spring Boot приложением со своей зоной ответственности (и отголосками Clean Architecture...).

*   **API Gateway:** Маршрутизирует внешние запросы.
    *   `POST /api/storage/files` -> `FileStoringService` (загрузка)
    *   `GET /api/storage/files/{id}` -> `FileStoringService` (скачивание)
    *   `GET /api/storage/files/{id}/metadata` -> `FileStoringService` (метаданные)
    *   `POST /api/analysis` -> `FileAnalysisService` (запуск анализа)
    *   `GET /api/analysis/{id}` -> `FileAnalysisService` (результат анализа)
*   **File Storing Service:** Управляет хранением файлов и их метаданными.
*   **File Analysis Service:** Выполняет анализ текста и хранит результаты. Взаимодействует с `FileStoringService` для получения содержимого файлов.

Все сервисы предназначены для запуска в Docker-контейнерах с использованием Docker Compose.


## Сборка и запуск

### Предварительные требования

*   Java Development Kit (JDK) 17 или выше
*   Maven
*   Docker
*   Docker Compose

### Сборка проекта

**Соберите все модули из корня (используя Maven):**

```bash
    mvn clean package -DskipTests
```

### Запуск системы с использованием Docker Compose

1.  **Убедитесь, что Docker и Docker Compose установлены и запущены.**
2.  **Очистите предыдущие Docker-ресурсы:**
    Если у вас были предыдущие запуски этой конфигурации, выполните:
    ```bash
    docker-compose down -v
    ```
3.  **Запустите все сервисы:**
    Находясь в корне проекта, выполните:
    ```bash
    docker-compose up --build
    ```
    
    После успешного запуска будут доступны следующие сервисы:
    *   **API Gateway:** `http://localhost:8080`
    
    *   **File Storing Service:** (внутренний, доступ через Gateway, но если порт проброшен) `http://localhost:8081`
        *   Swagger UI: `http://localhost:8081/swagger-ui-file-storing.html`
        
    *   **File Analysis Service:** (внутренний, доступ через Gateway, но если порт проброшен) `http://localhost:8082`
        *   Swagger UI: `http://localhost:8082/swagger-ui-file-analysis.html`
        
    *   **PostgreSQL:** Доступен на `localhost:5431` для подключения клиентов СУБД.

4.  **Остановка системы и освобождение ресурсов:**
    ```bash
    docker-compose down -v
    ```


## Тестирование API


###  **Коллекция Postman:**

Для удобства тестирования можно использовать коллекцию Postman: [HSE Text Scanner API.postman_collection.json](HSE%20Text%20Scanner%20API.postman_collection.json). Импортируйте ее в Postman.

Рекомендуется создать окружение (Environment) в Postman с переменной `GATEWAY_BASE_URL` и значением `http://localhost:8080`, или сразу импортировать из [Local HSE Scanner.postman_environment.json](Local%20HSE%20Scanner.postman_environment.json).
    
Для тестов можно взять файл [check.txt](check.txt).

### **curl**

1.  **Загрузка файла:**
    ```bash
    curl -X POST \
      http://localhost:8080/api/storage/files \
      -H "Content-Type: multipart/form-data" \
      -F "file=@/путь/к/вашему/файлу.txt"
    ```

2.  **Получение метаданных файла (замените `{fileId}`):**
    ```bash
    curl -X GET http://localhost:8080/api/storage/files/{fileId}/metadata
    ```

3.  **Скачивание файла (замените `{fileId}`):**
    ```bash
    curl -X GET http://localhost:8080/api/storage/files/{fileId} -o downloaded_file.txt
    ```

4.  **Запуск анализа файла (замените `{fileId}`):**
    ```bash
    curl -X POST \
      http://localhost:8080/api/analysis \
      -H "Content-Type: application/json" \
      -d '{"fileId": "{fileId}"}'
    ```

5.  **Получение результата анализа (замените `{fileId}`):**
    ```bash
    curl -X GET http://localhost:8080/api/analysis/{fileId}
    ```