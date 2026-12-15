package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.audio.IqroAudioPlayer
import com.example.data.local.IqroDatabase
import com.example.data.local.UserPreferencesRepository
import com.example.ui.navigation.IqroApp
import com.example.ui.theme.JuzAmmaTheme
import com.example.ui.viewmodel.IqroViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    val database = IqroDatabase.getInstance(applicationContext)
    val preferencesRepository = UserPreferencesRepository(applicationContext)
    val audioPlayer = IqroAudioPlayer(applicationContext)

    setContent {
      JuzAmmaTheme {
        val viewModel: IqroViewModel =
          viewModel(
            factory =
              IqroViewModel.provideFactory(
                dao = database.iqroDao(),
                preferencesRepository = preferencesRepository,
                audioPlayer = audioPlayer,
              )
          )
        IqroApp(viewModel = viewModel)
      }
    }
  }
}
