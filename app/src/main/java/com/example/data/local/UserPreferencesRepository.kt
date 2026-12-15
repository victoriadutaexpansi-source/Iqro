package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.iqroDataStore: DataStore<Preferences> by preferencesDataStore(name = "iqro_prefs")

class UserPreferencesRepository(private val context: Context) {
  private object Keys {
    val ARABIC_FONT_LEVEL = intPreferencesKey("arabic_font_level")
    val SHOW_LATIN = booleanPreferencesKey("show_latin")
    val SHOW_COLOR_CODING = booleanPreferencesKey("show_color_coding")
    val PLAYBACK_SPEED = floatPreferencesKey("playback_speed")
    val LAST_OPENED_JILID = intPreferencesKey("last_opened_jilid")
  }

  val preferences: Flow<UserPreferences> =
    context.iqroDataStore.data.map { prefs ->
      UserPreferences(
        arabicFontLevel = prefs[Keys.ARABIC_FONT_LEVEL] ?: 1,
        showLatin = prefs[Keys.SHOW_LATIN] ?: true,
        showColorCoding = prefs[Keys.SHOW_COLOR_CODING] ?: true,
        playbackSpeed = prefs[Keys.PLAYBACK_SPEED] ?: 0.85f,
        lastOpenedJilid = prefs[Keys.LAST_OPENED_JILID] ?: 1,
      )
    }

  suspend fun setArabicFontLevel(level: Int) {
    context.iqroDataStore.edit { it[Keys.ARABIC_FONT_LEVEL] = level.coerceIn(0, 2) }
  }

  suspend fun setShowLatin(show: Boolean) {
    context.iqroDataStore.edit { it[Keys.SHOW_LATIN] = show }
  }

  suspend fun setShowColorCoding(show: Boolean) {
    context.iqroDataStore.edit { it[Keys.SHOW_COLOR_CODING] = show }
  }

  suspend fun setPlaybackSpeed(speed: Float) {
    context.iqroDataStore.edit { it[Keys.PLAYBACK_SPEED] = speed }
  }

  suspend fun setLastOpenedJilid(jilid: Int) {
    context.iqroDataStore.edit { it[Keys.LAST_OPENED_JILID] = jilid.coerceIn(1, 6) }
  }
}
