package com.example.note

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.note.repositories.NoteRepository
import com.example.note.ui.NoteScreen
import com.example.note.ui.theme.NoteTheme
import com.example.note.viewmodels.NoteViewModel
import com.example.note.viewmodels.NoteViewModelFactory

class MainActivity : ComponentActivity() {
    companion object {
        const val TAG = "MainActivity"
    }

    private val viewModel: NoteViewModel by viewModels {
        try {
            Log.d(TAG, "初始化 ViewModel...")
            val repository = NoteRepository(applicationContext)
            Log.d(TAG, "Repository 初始化成功")
            NoteViewModelFactory(repository)
        } catch (e: Exception) {
            Log.e(TAG, "ViewModel 初始化失败: ${e.message}", e)
            throw e
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate 开始")
        enableEdgeToEdge()
        setContent {
            NoteTheme {
                NoteScreen(viewModel)
            }
        }
        Log.d(TAG, "onCreate 完成")
    }
}
