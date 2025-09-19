package com.mayhestagilangm.testkerja.casestudy

import android.os.Bundle
import androidx.compose.material3.MaterialTheme
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.mayhestagilangm.testkerja.casestudy.ui.navigation.AppNavGraph



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavGraph()
            }
        }
    }
}
