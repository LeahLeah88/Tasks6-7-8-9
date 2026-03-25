package com.example.quizappsqlite

import android.content.Context

object Prefs {
    private const val FILE = "quiz_prefs"
    private const val KEY_NAME = "user_name"

    fun saveName(context: Context, name: String) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_NAME, name)
            .apply()
    }

    fun loadName(context: Context): String {
        return context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .getString(KEY_NAME, "") ?: ""
    }
}
