[English](README.md) | [Русский](README.ru.md)

# Java Maven Archetypes

Набор Maven-архетипов для быстрого старта Java проектов.

* **Group ID (локальный):** `io.github.tofa2021`
* **Group ID (JitPack):** `com.github.Tofa2021.MavenArchetypes`

---

## Доступные архетипы

### 1. Quick Archetype (`quick-archetype`)
Минималистичный шаблон для чистого Java-проекта.
* **Структура:** базовый класс `Main.java`, настроенный `pom.xml` и `.gitignore`.

### 2. Base Archetype (`base-archetype`)
Стандартный базовый шаблон для чистого Java-проекта с поддержкой ресурсов и тестов.
* **Структура:** `Main.java`, `application.properties`, базовый тест `MainTest.java`, `pom.xml` и `.gitignore`.

### 3. Console Menu Archetype (`console-menu-archetype`)
Шаблон для консольных приложений с готовым каркасом интерактивного меню.
* **Структура:**
  * `core` — основная бизнес-логика.
  * `ui.config` — фабрика, адаптер и конфигурация консольного меню (`ConsoleMenu`, `ConsoleMenuFactory`, `ConsoleMenuAdapter`).
  * `ui.action` — действия пользователя.
  * `Main.java` и базовый тест `MainTest.java`.

### 4. Hexagonal Archetype (`hexagonal-archetype`)
Шаблон чистого Java-проекта, организованный по принципам гексагональной архитектуры.
* **Структура:**
  * `domain` (`model`, `exception`) — ядро бизнес-логики и доменные модели.
  * `application` (`service`, `port`) — сценарии использования и интерфейсы портов.
  * `infrastructure` (`web`, `persistence`) — внешние адаптеры.

### 5. Spring Layered Archetype (`spring-layered-archetype`)
Классическая слоистая архитектура для проектов на Spring Boot.
* **Структура:**
  * `config` — конфигурации Spring.
  * `controller` — REST-контроллеры.
  * `service` — слой бизнес-логики.
  * `repository` — слой доступа к данным.
  * `model` — сущности.
  * `exception` — обработка исключений.

### 6. Spring Hexagonal Archetype (`spring-hexagonal-archetype`)
Гексагональная архитектура, адаптированная под экосистему Spring Boot.
* **Структура:**
  * `domain` (`model`, `exception`) — независимое доменное ядро.
  * `application` (`service`, `port`) — сервисы приложения и порты.
  * `infrastructure` (`config`, `web/dto`, `persistence/model`, `persistence/repository`) — Spring-компоненты, контроллеры, DTO, JPA-сущности и репозитории.

---

## Создание проекта на основе архетипа без установки (через JitPack)
Перед созданием проекта нужно прописать JitPack в свой файл настроек Maven (`~/.m2/settings.xml`).
1. Создать профиль.
2. Добавить внутри него репозиторий с обязательным идентификатором `archetype` и адресом `https://jitpack.io`.
3. Активировать этот профиль в блоке активных профилей.

### Вариант А. Через консоль
Выполните в терминале (в папке, где должен создаться проект):

```bash
mvn archetype:generate "-DarchetypeGroupId=com.github.Tofa2021.MavenArchetypes" "-DarchetypeArtifactId=<выбранный-архетип>" "-DarchetypeVersion=<версия-архетипа>" "-DgroupId=<ваш-group-id>" "-DartifactId=<ваш-artifact-id>" "-Dversion=<ваша-версия>" "-DinteractiveMode=false"
```
*(Замените `<выбранный-архетип>`, `<версия-архетипа>`, `<ваш-group-id>`, `<ваш-artifact-id>` и `<ваша-версия>` на нужные)*

### Вариант Б. Через IntelliJ IDEA
1. Нажмите **File → New → Project...**
2. В левом меню выберите **Maven Archetype**.
3. Нажмите **Add...** и укажите:
   * **GroupId:** `com.github.Tofa2021.MavenArchetypes`
   * **ArtifactId:** `<выбранный-архетип>`
   * **Version:** `<версия-архетипа>`
   * **Repository:** `https://jitpack.io` *(Можно оставить пустым, если настроены `settings.xml` в `~/.m2`)*
4. Выберите добавленный архетип из списка и нажмите **Create**.

---

## Установка архетипа и создание проекта на его основе
Если вы хотите использовать архетипы офлайн, сначала установите их в локальный Maven-репозиторий.

### Шаг 1. Установка в локальный репозиторий

#### Вариант А. Сборка из исходников

```bash
git clone https://github.com/Tofa2021/MavenArchetypes.git
cd MavenArchetypes
mvn clean install
```

#### Вариант Б. Установка готовых файлов из GitHub Releases
1. Перейдите на страницу **[Releases](https://github.com/Tofa2021/MavenArchetypes/releases)** этого репозитория.
2. Скачайте оба файла (`.jar` и `.pom`) для нужного архетипа.
3. Откройте терминал в папке со скачанными файлами и выполните:

```bash
mvn install:install-file "-Dfile=<выбранный-архетип>-<версия-архетипа>.jar" "-DpomFile=<выбранный-архетип>-<версия-архетипа>.pom"
```
*(Замените `<выбранный-архетип>` и `<версия-архетипа>` на нужные)*

---

### Шаг 2. Генерация проекта из локального репозитория

#### Вариант А. Через консоль (Maven CLI)
После установки архетипа выполните в целевой директории:

```bash
mvn archetype:generate "-DarchetypeGroupId=io.github.tofa2021" "-DarchetypeArtifactId=<выбранный-архетип>" "-DarchetypeVersion=<версия-архетипа>" "-DgroupId=<ваш-group-id>" "-DartifactId=<ваш-artifact-id>" "-Dversion=<ваша-версия>" "-DinteractiveMode=false"
```
*(Замените `<выбранный-архетип>`, `<версия-архетипа>`, `<ваш-group-id>`, `<ваш-artifact-id>` и `<ваша-версия>` на нужные)*

#### Вариант Б. Через IntelliJ IDEA
1. Нажмите **File → New → Project...**
2. В левом меню выберите **Maven Archetype**.
3. Нажмите **Add...** и укажите координаты установленного архетипа:
   * **GroupId:** `io.github.tofa2021`
   * **ArtifactId:** `<выбранный-архетип>`
   * **Version:** `<версия-архетипа>`
4. Выберите добавленный архетип из списка и нажмите **Create**.
