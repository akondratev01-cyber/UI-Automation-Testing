# UI Automation Testing

Итоговый проект по автоматизации тестирования WEB-сайта и мобильного приложения.

В проекте реализованы 9 UI-тестов: 6 для сайта «Литрес» и 3 для Android-приложения Wikipedia. Тесты написаны на Java с использованием Selenium WebDriver, Appium и TestNG. Для сборки и запуска используется Maven. Код организован по подходу Page Object Model (POM).

## Инструменты

- Java (компиляция под Java 17)
- Maven
- Selenium WebDriver и Google Chrome
- Appium с драйвером UiAutomator2
- Android Emulator (Pixel 8)
- TestNG

## Структура проекта

Основной код тестов находится в `src/test/java/ru/skillfactory/`:

```text
src/test/java/ru/skillfactory/
├── tests/
│   ├── web/
│   │   └── LitresSmokeTest.java
│   └── mobile/
│       └── WikipediaMobileTest.java
└── pages/
    ├── litres/
    │   ├── LitresHomePage.java
    │   ├── LitresSearchResultsPage.java
    │   └── LitresBookDetailsPage.java
    └── wikipedia/
        ├── WikipediaHomePage.java
        ├── WikipediaSearchPage.java
        ├── WikipediaArticlePage.java
        └── WikipediaSavedPage.java
```

В классах `tests` описаны сценарии и проверки, а в классах `pages` — действия с элементами интерфейса.

## Тестовые сценарии

### WEB — Литрес

1. Открытие главной страницы сайта.
2. Открытие страницы книги «Дюна».
3. Поиск книги «Дюна».
4. Проверка автора книги — Фрэнк Герберт.
5. Переход к карточке книги из результатов поиска.
6. Применение фильтра «Текст».

### MOBILE — Wikipedia

1. **MOB-01:** поиск статьи «Москва» на русском языке.
2. **MOB-02:** открытие найденной статьи.
3. **MOB-03:** сохранение статьи и проверка её наличия в разделе Saved.

Перед сохранением статья проверяется на наличие в Saved. Если она уже сохранена, тест удаляет её и затем сохраняет повторно.

## Подготовка к запуску

Для WEB-тестов нужны Java, Maven и установленный Google Chrome.

Для запуска MOBILE-тестов необходимо:
- Установить Android Studio и настроить Android SDK.
- Создать и запустить Android-эмулятор. Тестирование выполнялось на Pixel 8 с Android 15.
- Установить приложение Wikipedia (```org.wikipedia```).
- Установить Appium и драйвер UiAutomator2.
- Запустить Appium-сервер по адресу ```http://127.0.0.1:4723```.
- Проверить подключение эмулятора командой ```adb devices```.

Если драйвер UiAutomator2 ещё не установлен, выполнить:

```powershell
appium driver install uiautomator2
```

Для запуска Appium-сервера выполнить:

```powershell
appium
```

Настройки подключения находятся в WikipediaMobileTest.java. При использовании другого эмулятора необходимо указать его фактический UDID. Работа тестов на других версиях Android и Wikipedia отдельно не проверялась.
## Запуск тестов

Команды выполняются из корневой папки проекта в PowerShell.

**Только WEB-тесты:**

```powershell
mvn "-Dtest=LitresSmokeTest" test
```

**Только MOBILE-тесты:**

```powershell
mvn "-Dtest=WikipediaMobileTest" test
```

**Все 9 функциональных тестов:**

```powershell
mvn "-Dtest=LitresSmokeTest,WikipediaMobileTest" test
```

Для проверки компиляции без запуска тестов:

```powershell
mvn test-compile
```

Отчёты Maven Surefire формируются в папке `target/surefire-reports`.

## Результат проверки

18 декабря 2026 года выполнен совместный запуск WEB- и MOBILE-тестов:

```text
Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Все 9 сценариев прошли успешно. Время полного запуска — около 1 минуты 51 секунды. Поскольку тесты работают с реальным сайтом и Android-эмулятором, результат следующих запусков может зависеть от доступности сайта, сети и состояния эмулятора.