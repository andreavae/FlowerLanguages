package com.example.flowerlanguages

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.flowerlanguages.FlowerActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("FlowerApp", "MainActivity onCreate")

        setContent {
            MainScreen()
        }
    }
}

@Composable
private fun MainScreen() {
    val ctx = LocalContext.current
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = {
                Log.d("FlowerApp", "CLICK: opening FlowerActivity")
                ctx.startActivity(Intent(ctx, FlowerActivity::class.java))
            }
        ) {
            Text("Start Flower Activity")
        }
    }
}