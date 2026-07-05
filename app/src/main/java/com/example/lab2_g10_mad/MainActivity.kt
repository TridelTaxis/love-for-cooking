package com.example.lab2_g10_mad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lab2_g10_mad.navigation.MainScreenContainer
import com.example.lab2_g10_mad.ui.theme.Lab2_g10_madTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

//   @Inject
//    lateinit var mockUpDatabase: MockUpDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        lifecycleScope.launch {
//        try {             mockUpDatabase.seedDatabase()
//         } catch (e: Exception) {
//              e.printStackTrace()
//           }
//       }

        enableEdgeToEdge()
        setContent {
            Lab2_g10_madTheme {
                MainScreenContainer()
            }
        }
    }
}
