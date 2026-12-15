# Автоматизация тестирования мобильного приложения «Мобильный хоспис»

Проект автоматизации UI-тестов мобильного приложения «Мобильный хоспис» (Android)
на языке Java с использованием Espresso и Allure.

## Окружение

- Android Studio
- Эмулятор Pixel 9a, Android 16.0 (API 36)
- Java
- Espresso
- Allure 3 (отчёты о результатах)
- minSdk 26
- Подключённые зависимости:

1. Android Test Orchestrator

- androidTestUtil 'androidx.test:orchestrator:1.6.1',
- testOptions {
  execution 'ANDROIDX_TEST_ORCHESTRATOR'
  }
- testInstrumentationRunnerArguments clearPackageData: 'true'

2. Espresso

- androidTestImplementation "androidx.test.ext:junit:1.3.0"
  androidTestImplementation "androidx.test.espresso:espresso-core:3.7.0"
  androidTestImplementation "androidx.test:runner:1.7.0"
  androidTestImplementation "androidx.test:rules:1.7.0"
  androidTestImplementation "androidx.test.espresso:espresso-intents:3.7.0"
  androidTestImplementation "androidx.test.espresso:espresso-contrib:3.7.0"

3. Allure 3

- androidTestImplementation "io.qameta.allure:allure-kotlin-android:2.4.0"

4. IdlingResources

- implementation 'androidx.test.espresso:espresso-idling-resource:3.7.0'

## Получение отчёта Allure 3

1. Для генерации отчётов и их просмотра в директории с папкой allure-results выполнить команду в командной строке: allure serve allure-results

## Структура проекта

```
app/src/androidTest/java/
├── pageobjects/       # Страницы экранов приложения
│                      (AuthorizationScreen, NewsScreen, MainScreen, QuotesScreen)
├── ru.edu.qamid.ui/             # Тестовые классы
                        (AuthTest Авторизация, QuotesTest Цитаты, NewsTest Новости)
```

## Список автоматизированных тестов

| ID  | Название                            | Что проверяет                           |
| --- | ----------------------------------- | --------------------------------------- |
| 1   | Авторизация (валидные данные)       | Вход с login2 / password2               |
| 2   | Выход из личного кабинета           | Log out                                 |
| 3   | Авторизация: не валидный логин      | Сообщение об ошибке валидации           |
| 4   | Авторизация: не валидный пароль     | Сообщение об ошибке валидации           |
| 5   | Авторизация: не валидные данные     | Сообщение об ошибке валидации           |
| 6   | Раздел цитаты: открытие страницы    | Переход в раздел тематических цитат     |
| 7   | Раздел цитаты: раскрытие цитаты     | Разворачивание цитаты до полного текста |
| 8   | Раздел новости: отображение списка  | Список новостей на вкладке News         |
| 9   | Раздел новости: удаление            | Кликабельность кнопки удаления          |
| 10  | Раздел новости: добавление          | Создание новости и проверка её в списке |
| 11  | Раздел новости: редактирование      | Изменение новости и сохранение правок   |
| 18  | Раздел новости: сортировка новостей | Кликабельность кнопки сортировка        |
| 19  | Раздел новости: фильтр новостей     | Фильтр новостей по категории            |
| 22  | Переход между вкладками             | Переход между вкладкми через меню       |
