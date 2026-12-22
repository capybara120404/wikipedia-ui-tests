# Wikipedia UI Tests

Автотесты пользовательских интерфейсов: веб-сайт Wikipedia (Selenium) и Android-приложение Wikipedia (Appium). Проект по курсу «Тестирование сервисов и приложений».

## Стек

- Java 25 (запуск на JDK 27), Maven
- TestNG
- Selenium WebDriver 4 — веб-тесты
- Appium Java Client 9 + Appium Server 4 + UiAutomator2 — мобильные тесты
- Браузер Chrome for Testing загружается Selenium Manager автоматически

## Покрытие

### Веб (https://en.wikipedia.org) — 4 сценария

1. Главная страница: заголовок и поле поиска отображаются.
2. Поиск возвращает результаты.
3. Открытие статьи: заголовок корректен.
4. Навигация: переход на страницу истории статьи (View history).

### Мобильные (Wikipedia Android) — 3 сценария

1. Запуск приложения: главный экран отображается.
2. Поиск статьи: результаты появляются.
3. Открытие статьи из поиска: страница статьи открывается.

## Структура

    src/test/java
      config/        ConfigLoader
      driver/        WebDriverFactory, AppiumDriverFactory
      pages/web/     HomePage, SearchResultsPage, ArticlePage
      pages/mobile/  MainScreen, SearchScreen, ArticleScreen
      tests/web/     BaseWebTest + 4 теста
      tests/mobile/  BaseMobileTest + 3 теста
    src/test/resources
      config.properties, testng-web.xml, testng-mobile.xml

## Требования

- JDK 17+ (проверено на 27)
- Maven 3.9+
- Node.js + npm (для Appium)
- Android SDK: platform-tools, emulator; эмулятор или реальное устройство
- Appium Server (проверено 4.1.0) + драйвер uiautomator2

## Запуск веб-тестов

Отдельная установка Chrome не нужна — браузер и драйвер загружает Selenium Manager.

    mvn test

или явно:

    mvn test -Pweb

## Запуск мобильных тестов

1. Установить официальный APK Wikipedia (сборка F-Droid из исходников Wikimedia):

   curl -L -o wikipedia.apk https://f-droid.org/repo/org.wikipedia_50622.apk
   adb install wikipedia.apk

2. Запустить эмулятор:

   emulator -avd Medium_Phone

3. Установить Appium и драйвер локально:

   npm install
   npx appium driver install uiautomator2

4. Один раз открыть приложение на эмуляторе и пройти онбординг (тесты используют `noReset=true`).

5. Поднять Appium Server и оставить работать:

   npx appium

6. В другом терминале:

   mvn test -Pmobile

## Конфигурация

`src/test/resources/config.properties`: URL сайта, браузер, таймауты, URL Appium, имя устройства, пакет и активность приложения.

## Отчёты

TestNG / Maven Surefire: `target/surefire-reports` (`testng-results.xml`, `index.html`).

## Проверено

- Chrome for Testing 159, Linux
- Эмулятор Medium_Phone (Android API 36)
- Appium 4.1.0, uiautomator2 10.8.6
- Wikipedia APK r/50622 (F-Droid)
