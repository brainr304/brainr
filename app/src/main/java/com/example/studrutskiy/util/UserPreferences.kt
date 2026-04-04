package com.example.studrutskiy.util

import android.content.Context

object UserPreferences {
    private const val PREFS_NAME = "stud_user_prefs"
    private const val KEY_FIRSTNAME = "firstname"
    private const val KEY_LASTNAME = "lastname"
    private const val KEY_AVATAR_URL = "avatar_url"
    private const val KEY_STUDENT_ID = "student_id"
    private const val KEY_COLLEGE_ID = "college_id"

    fun saveUser(context: Context, firstname: String?, lastname: String?, avatarUrl: String?, studentId: String?, collegeId: String?) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().apply {
            putString(KEY_FIRSTNAME, firstname)
            putString(KEY_LASTNAME, lastname)
            putString(KEY_AVATAR_URL, avatarUrl)
            putString(KEY_STUDENT_ID, studentId)
            putString(KEY_COLLEGE_ID, collegeId)
            apply()
        }
    }

    fun getCollegeId(context: Context): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_COLLEGE_ID, null)
    }

    fun getFirstname(context: Context): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_FIRSTNAME, null)
    }

    fun getLastname(context: Context): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_LASTNAME, null)
    }

    fun getAvatarUrl(context: Context): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_AVATAR_URL, null)
    }

    fun getStudentId(context: Context): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_STUDENT_ID, null)
    }

    fun clearUser(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().clear().apply()
    }
}
