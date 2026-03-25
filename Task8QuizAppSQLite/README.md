# Задание 8 — QuizAppSQLite (Kotlin)

Сделано по пунктам:
1) Имя на 1-ом экране сохраняется в **SharedPreferences** (`Prefs.kt`), и автоматически подставляется при следующем запуске.
2) Добавлена **SQLite** база (`QuizDbHelper.kt`) — таблица `questions` хранит вопрос, 4 варианта и правильный индекс.
3) 2-ой экран (QuizFragment) выводит тест:
   - после выбора варианта автоматически показывается следующий вопрос
   - после 5+ вопросов — переход на 3-й экран (ResultFragment) с результатом.

Тех. моменты:
- Navigation Component (`res/navigation/nav_graph.xml`)
- ViewBinding включен
- SplashScreen и новая иконка
- Мок-скрин: `screenshots/screenshot_mock_quiz.png`
- HTML/CSS имитация: `mock/index.html`
