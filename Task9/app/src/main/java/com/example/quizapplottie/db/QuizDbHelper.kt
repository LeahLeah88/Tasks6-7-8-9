package com.example.quizapplottie.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.quizapplottie.model.Question

class QuizDbHelper(context: Context) : SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE_QUESTIONS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_TEXT TEXT NOT NULL,
                $COL_A TEXT NOT NULL,
                $COL_B TEXT NOT NULL,
                $COL_C TEXT NOT NULL,
                $COL_D TEXT NOT NULL,
                $COL_CORRECT INTEGER NOT NULL
            );
            """.trimIndent()
        )
        seed(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_QUESTIONS")
        onCreate(db)
    }

    fun getQuestions(limit: Int = 5): List<Question> {
        val db = readableDatabase
        val list = mutableListOf<Question>()
        val c = db.rawQuery(
            "SELECT * FROM $TABLE_QUESTIONS ORDER BY RANDOM() LIMIT ?",
            arrayOf(limit.toString())
        )
        c.use { cur ->
            val idIdx = cur.getColumnIndexOrThrow(COL_ID)
            val tIdx = cur.getColumnIndexOrThrow(COL_TEXT)
            val aIdx = cur.getColumnIndexOrThrow(COL_A)
            val bIdx = cur.getColumnIndexOrThrow(COL_B)
            val cIdx = cur.getColumnIndexOrThrow(COL_C)
            val dIdx = cur.getColumnIndexOrThrow(COL_D)
            val corIdx = cur.getColumnIndexOrThrow(COL_CORRECT)

            while (cur.moveToNext()) {
                list.add(
                    Question(
                        id = cur.getLong(idIdx),
                        text = cur.getString(tIdx),
                        a = cur.getString(aIdx),
                        b = cur.getString(bIdx),
                        c = cur.getString(cIdx),
                        d = cur.getString(dIdx),
                        correctIndex = cur.getInt(corIdx)
                    )
                )
            }
        }
        return list
    }

    private fun seed(db: SQLiteDatabase) {
        val items = listOf(
            Question(0, "Что такое Lottie?", "Библиотека анимаций", "База данных", "Компонент навигации", "Сервис", 0),
            Question(0, "Где можно хранить имя пользователя?", "SQLite", "SharedPreferences", "Drawable", "Manifest", 1),
            Question(0, "SQLite — это…", "Облачная БД", "Встроенная локальная БД", "Фреймворк UI", "Язык разметки", 1),
            Question(0, "ViewBinding нужен, чтобы…", "Генерировать SQL", "Безопасно обращаться к View", "Сжимать картинки", "Менять тему системы", 1),
            Question(0, "Navigation Component помогает…", "Навигации между экранами", "Рисовать Canvas", "Шифровать файлы", "Ставить будильник", 0),
            Question(0, "Шрифт в Android можно задать через…", "Theme/Style", "SQLite таблицу", "BroadcastReceiver", "JNI", 0)
        )
        items.forEach { q ->
            val cv = ContentValues().apply {
                put(COL_TEXT, q.text)
                put(COL_A, q.a)
                put(COL_B, q.b)
                put(COL_C, q.c)
                put(COL_D, q.d)
                put(COL_CORRECT, q.correctIndex)
            }
            db.insert(TABLE_QUESTIONS, null, cv)
        }
    }

    companion object {
        private const val DB_NAME = "quiz.db"
        private const val DB_VERSION = 1

        const val TABLE_QUESTIONS = "questions"
        const val COL_ID = "id"
        const val COL_TEXT = "text"
        const val COL_A = "a"
        const val COL_B = "b"
        const val COL_C = "c"
        const val COL_D = "d"
        const val COL_CORRECT = "correct"
    }
}
