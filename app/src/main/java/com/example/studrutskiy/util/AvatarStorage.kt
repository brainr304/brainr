package com.example.studrutskiy.util

import android.content.Context
import android.net.Uri

object AvatarStorage {
    private const val PREFS_NAME = "avatar_prefs"
    private const val KEY_AVATAR_URI = "avatar_uri"

    /**
     * Saves the provided URI to SharedPreferences.
     * Note: For this to work across app restarts for gallery images,
     * the URI permission must be persisted by the caller if it's from Photo Picker.
     */
    fun saveAvatarUri(context: Context, uri: Uri) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_AVATAR_URI, uri.toString()).apply()
    }

    /**
     * Retrieves the saved avatar URI from SharedPreferences.
     */
    fun getAvatarUri(context: Context): Uri? {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val uriString = prefs.getString(KEY_AVATAR_URI, null)
        return if (uriString != null) Uri.parse(uriString) else null
    }

    /**
     * Clears the saved avatar URI.
     */
    fun clearAvatar(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().remove(KEY_AVATAR_URI).apply()
    }
}
