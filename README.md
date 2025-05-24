# Мини-дз №2

## Реализованный функционал

*   **Добавление/удаление животного:** [`AnimalController.java`](file-storing-service/src/main/java/edu/hse/sd/presentation/controller/AnimalController.java), [`AnimalApplicationService.java`](file-storing-service/src/main/java/edu/hse/sd/application/service/AnimalApplicationService.java), [`Animal.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/animal/Animal.java).
*   **Добавление/удаление вольера:** [`EnclosureController.java`](file-storing-service/src/main/java/edu/hse/sd/presentation/controller/EnclosureController.java), [`EnclosureApplicationService.java`](file-storing-service/src/main/java/edu/hse/sd/application/service/EnclosureApplicationService.java), [`Enclosure.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/enclosure/Enclosure.java).
*   **Перемещение животного:** [`AnimalController.java`](file-storing-service/src/main/java/edu/hse/sd/presentation/controller/AnimalController.java), [`AnimalApplicationService.java`](file-storing-service/src/main/java/edu/hse/sd/application/service/AnimalApplicationService.java), [`AnimalTransferService.java`](file-storing-service/src/main/java/edu/hse/sd/domain/service/AnimalTransferService.java).
*   **Работа с расписанием кормлений (CRUD):** [`FeedingController.java`](file-storing-service/src/main/java/edu/hse/sd/presentation/controller/FeedingController.java), [`FeedingApplicationService.java`](file-storing-service/src/main/java/edu/hse/sd/application/service/FeedingApplicationService.java), [`FeedingSchedule.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/feeding/FeedingSchedule.java).
*   **Просмотр статистики:** [`StatisticsController.java`](file-storing-service/src/main/java/edu/hse/sd/presentation/controller/StatisticsController.java), [`StatisticsApplicationService.java`](file-storing-service/src/main/java/edu/hse/sd/application/service/StatisticsApplicationService.java), [`ZooStatisticsService.java`](file-storing-service/src/main/java/edu/hse/sd/domain/service/ZooStatisticsService.java).
*   **Дополнительные операции:** Лечение (`heal`), уборка (`clean`), отметка выполнения кормления (`markAsDone`) реализованы в соответствующих контроллерах, сервисах и доменных моделях.
*   **Обработка доменных событий:** Реализованы события [`AnimalMovedEvent.java`](file-storing-service/src/main/java/edu/hse/sd/domain/event/AnimalMovedEvent.java), [`FeedingTimeEvent.java`](file-storing-service/src/main/java/edu/hse/sd/domain/event/FeedingTimeEvent.java) и базовый слушатель [`ZooEventListener.java`](file-storing-service/src/main/java/edu/hse/sd/application/listener/ZooEventListener.java).

## Примененные концепции Domain-Driven Design (DDD)

*   **Богатая Доменная Модель:** Бизнес-логика и инварианты инкапсулированы внутри сущностей ([`Animal.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/animal/Animal.java), [`Enclosure.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/enclosure/Enclosure.java), [`FeedingSchedule.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/feeding/FeedingSchedule.java)).
*   **Value Objects (VOs):** Идентификаторы ([`AnimalId.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/animal/AnimalId.java), [`EnclosureId.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/enclosure/EnclosureId.java), ...) и перечисления ([`Gender.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/animal/Gender.java), [`EnclosureType.java`](file-storing-service/src/main/java/edu/hse/sd/domain/model/enclosure/EnclosureType.java), ...) используются для представления неизменяемых концепций и ограничений.
*   **Агрегаты:** `Animal`, `Enclosure`, `FeedingSchedule` выступают корнями агрегатов, ссылаясь друг на друга через ID (VOs) для поддержания границ.
*   **Репозитории:** Интерфейсы репозиториев определены в `domain.repository` (например, [`AnimalRepository.java`](file-storing-service/src/main/java/edu/hse/sd/domain/repository/AnimalRepository.java)), абстрагируя хранение данных.
*   **Доменные Сервисы:** Логика, координирующая несколько агрегатов, вынесена в сервисы `domain.service` (например, [`AnimalTransferService.java`](file-storing-service/src/main/java/edu/hse/sd/domain/service/AnimalTransferService.java), [`ZooStatisticsService.java`](file-storing-service/src/main/java/edu/hse/sd/domain/service/ZooStatisticsService.java)).
*   **Доменные События:** Используются для сигнализации о значимых событиях в домене ([`AnimalMovedEvent.java`](file-storing-service/src/main/java/edu/hse/sd/domain/event/AnimalMovedEvent.java), [`FeedingTimeEvent.java`](file-storing-service/src/main/java/edu/hse/sd/domain/event/FeedingTimeEvent.java)).
*   **Единый Язык:** Именование классов, методов и полей соответствует терминам предметной области.

## Примененные принципы Clean Architecture

*   **Слоистая архитектура:** Проект разделен на пакеты `domain`, `application`, `infrastructure`, `presentation`.
*   **Зависимости внутрь:** Зависимости направлены строго от внешних слоев (`presentation`, `infrastructure`) к внутренним (`application`, `domain`). `domain` не имеет внешних зависимостей.
*   **Инверсия зависимостей:** `application` и `domain` зависят от абстракций (интерфейсов репозиториев в `domain.repository`), а не от конкретных реализаций в `infrastructure`.
*   **Изоляция бизнес-логики:** Основная бизнес-логика находится в слоях `domain` и `application`, отделена от деталей UI и базы данных.
*   **Адаптеры:** Репозитории в `infrastructure` ([`H2AnimalRepository.java`](file-storing-service/src/main/java/edu/hse/sd/infrastructure/persistence/h2/H2AnimalRepository.java), ...) выступают адаптерами между доменными интерфейсами и конкретной технологией хранения (JPA/H2). Контроллеры в `presentation` - адаптеры для REST API.

## Сборка и запуск

### Предварительные требования

*   Java Development Kit (JDK) 17 или выше
*   Maven

### Сборка проекта

0.  **Если используется IDE (предпочтительно):**

    Если вы используете IDE, вы можете запустить `Application.java` напрямую (так проще).


1.  **Соберите приложение (используя Maven):**

    ```bash
    mvn clean install
    ```

2.  **Запустите приложение:**

Если вы используете MacOS/Linux:

```bash
    mvn exec:java -Dexec.mainClass="edu.hse.sd.Application"
```

Если Windows:

```bash
    mvn exec:java "-Dexec.mainClass=edu.hse.sd.Application"
```
