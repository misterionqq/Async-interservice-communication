# Мини-дз №1

## Структура проекта

* [MainApplication.java](src/main/java/edu/hse/sd/MainApplication.java) - основной файл, который запускает приложение.
* [container](src/main/java/edu/hse/sd/container) - пакет, содержащий классы для внедрения зависимостей.
* [entity](src/main/java/edu/hse/sd/entity) - пакет, содержащий классы сущностей.
* [factory](src/main/java/edu/hse/sd/factory) - пакет, содержащий классы фабрик для создания объектов.
* [service](src/main/java/edu/hse/sd/service) - пакет, содержащий классы для бизнес-логики приложения. 
* [ui](src/main/java/edu/hse/sd/ui) - пакет, содержащий классы для пользовательского интерфейса.
* [test](src/test) - unit-тесты приложения.

## Принципы SOLID, примененные в проекте

*   **Принцип Единственной Ответственности (SRP):**
    *   [AnimalFactory.java](src/main/java/edu/hse/sd/factory/AnimalFactory.java): Отвечает *только* за создание объектов `Animal`.
    *   [ThingFactory.java](src/main/java/edu/hse/sd/factory/ThingFactory.java): Отвечает *только* за создание объектов `Thing`.
    *   [VeterinaryClinic.java](src/main/java/edu/hse/sd/service/VeterinaryClinic.java): Отвечает *только* за логику ветеринарной клиники.
    *   [Zoo.java](src/main/java/edu/hse/sd/service/Zoo.java): Управляет списком животных и предметов.
    *   [ConsoleMenu.java](src/main/java/edu/hse/sd/ui/ConsoleMenu.java): Отвечает только за отображение меню и получение ввода пользователя.


*   **Принцип Открытости/Закрытости (OCP):**
    *   Класс [Animal](src/main/java/edu/hse/sd/entity/animal/Animal.java) открыт для расширения (вы можете создавать новые типы животных, наследуя его), но закрыт для модификации (вам не нужно изменять сам класс `Animal`, чтобы добавить новый тип животного).
    *   Приложение можно расширить новыми пунктами меню, не изменяя существующие.
    *   Метод [Zoo.addAnimal()](src/main/java/edu/hse/sd/service/Zoo.java) может быть расширен для обработки различных типов животных по-разному, без изменения его основной логики.


*   **Принцип Подстановки Барбары Лисков (LSP):**
    *   Подклассы [Animal](src/main/java/edu/hse/sd/entity/animal/Animal.java) (например, [Tiger](src/main/java/edu/hse/sd/entity/animal/Tiger.java), [Monkey](src/main/java/edu/hse/sd/entity/animal/Monkey.java)) можно использовать везде, где ожидается класс `Animal`, без нарушения работы приложения. Все они наследуют базовые методы и свойства `Animal`.
    *   Класс [Herbo](src/main/java/edu/hse/sd/entity/animal/Herbo.java) расширяет [Animal](src/main/java/edu/hse/sd/entity/animal/Animal.java) и соответствует LSP. Любая функция, принимающая `Animal`, также должна иметь возможность принимать `Herbo` без каких-либо неожиданных последствий.
    *   Интерфейс [IInventory](src/main/java/edu/hse/sd/entity/IInventory.java) гарантирует, что любой объект, реализующий его, может использоваться взаимозаменяемо, когда требуется функциональность инвентаря.


*   **Принцип Разделения Интерфейсов (ISP):**
    *   [IAlive](src/main/java/edu/hse/sd/entity/IAlive.java) и [IInventory](src/main/java/edu/hse/sd/entity/IInventory.java) - это узкие, специфические интерфейсы. Животному нужно только реализовать `IAlive` (который требует `getFood()`), а предмету - только `IInventory` (который требует `getNumber()`). Классы не обязаны реализовывать методы, которые им не нужны.


*   **Принцип Инверсии Зависимостей (DIP):**
    *   Класс [Zoo](src/main/java/edu/hse/sd/service/Zoo.java) зависит от *абстракции* [VeterinaryClinic](src/main/java/edu/hse/sd/service/VeterinaryClinic.java), а не от конкретной реализации.
    *   [DIContainer](src/main/java/edu/hse/sd/container/DIContainer.java) реализует DIP, потому что `Zoo` не создает экземпляр конкретного класса `VeterinaryClinic` самостоятельно.

## Сборка и запуск

### Предварительные требования

*   Java Development Kit (JDK) 17 или выше
*   Maven

### Сборка проекта

0.  **Если используется IDE (предпочтительно):**

    Если вы используете IDE, вы можете запустить `MainApplication.java` напрямую (так проще).
-
    Почему-то сборка непосредственно через консоль на Windows работает некорректно (хотя в intellij IDEA все запускается исправно), но на Linux и MacOS все хорошо.


1.  **Соберите приложение (используя Maven):**

    ```bash
    mvn clean install
    ```

2.  **Запустите приложение:**

    ```bash
    mvn exec:java -Dexec.mainClass="edu.hse.sd.MainApplication"
    ```



Пример работы:

```text
Выберите действие:
1. Добавить животное
2. Добавить вещь
3. Показать общее потребление пищи
4. Показать контактных животных
5. Показать всех животных
6. Показать все вещи
7. Выйти
> 1
Введите тип животного (monkey, rabbit, tiger, wolf):
> monkey
Введите количество еды:
> 10
Введите уровень доброты:
> 5
Введите уровень здоровья:
> 6
Животное добавлено в зоопарк.

---------------------------

Выберите действие:
1. Добавить животное
2. Добавить вещь
3. Показать общее потребление пищи
4. Показать контактных животных
5. Показать всех животных
6. Показать все вещи
7. Выйти
> 7