package com.example.note.repositories

import android.content.Context
import com.example.note.data.Note
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class NoteRepository(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    private val _allNotes = MutableStateFlow(loadNotes())
    val allNotes: StateFlow<List<Note>> = _allNotes

    suspend fun insertNote(note: Note) = withContext(Dispatchers.IO) {
        val currentNotes = _allNotes.value
        val nextId = (currentNotes.maxOfOrNull { it.id } ?: 0) + 1
        val noteToSave = note.copy(id = nextId)
        saveNotes(listOf(noteToSave) + currentNotes)
    }

    suspend fun deleteNote(note: Note) = withContext(Dispatchers.IO) {
        saveNotes(_allNotes.value.filterNot { it.id == note.id })
    }

    suspend fun getNoteById(id: Int): Note? = withContext(Dispatchers.IO) {
        _allNotes.value.firstOrNull { it.id == id }
    }

    private fun loadNotes(): List<Note> {
        val rawJson = prefs.getString(KEY_NOTES, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(rawJson)
            List(array.length()) { index ->
                val item = array.getJSONObject(index)
                Note(
                    id = item.optInt("id"),
                    title = item.optString("title"),
                    content = item.optString("content"),
                    createdAt = item.optLong("createdAt", System.currentTimeMillis())
                )
            }.sortedByDescending { it.createdAt }
        }.getOrDefault(emptyList())
    }

    private fun saveNotes(notes: List<Note>) {
        val sortedNotes = notes.sortedByDescending { it.createdAt }
        val array = JSONArray()
        sortedNotes.forEach { note ->
            array.put(
                JSONObject()
                    .put("id", note.id)
                    .put("title", note.title)
                    .put("content", note.content)
                    .put("createdAt", note.createdAt)
            )
        }
        prefs.edit().putString(KEY_NOTES, array.toString()).apply()
        _allNotes.value = sortedNotes
    }

    private companion object {
        const val PREFS_NAME = "notes_store"
        const val KEY_NOTES = "notes"
    }
}
