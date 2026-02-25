package com.example.exerciciogamelayout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exerciciogamelayout.ui.theme.ExercicioGameLayoutTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExercicioGameLayoutTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   GameScreen(modifier = Modifier.padding(innerPadding))
                   // GameOverScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun GameScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0, 0, 0))
            .padding(vertical = 24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            InfoRow(modifier = Modifier)
            AndroidRow(modifier = Modifier)
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                contentDescription = "Logo",
                painter = painterResource(R.drawable.outline_adb_24),
                colorFilter = ColorFilter.tint(Color(255, 255, 255)),
                modifier = Modifier
                    .size(64.dp)
                    .fillMaxWidth()
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color(72, 72, 72, 255)),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    "Press Start",
                    color = Color(255, 255, 255),
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Serif,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }


    }
}


@Composable
fun AndroidEnemy(modifier: Modifier = Modifier, color: Color) {
    Image(
        modifier = modifier,
        painter = painterResource(R.drawable.outline_android_24),
        colorFilter = ColorFilter.tint(color = color),
        contentDescription = "Android Enemy"
    )
}

@Composable
fun InfoRow(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Column(
            modifier = Modifier

        ) {
            Text(
                "SCORE: 0050",
                color = Color(255, 255, 255),
                fontFamily = FontFamily.Serif
            )
        }

        Column() {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "LIVES:",
                    color = Color(255, 255, 255),
                    fontFamily = FontFamily.Serif
                )
                AndroidEnemy(
                    modifier = Modifier.size(24.dp),
                    color = Color(253, 241, 14, 255)
                )
                AndroidEnemy(
                    modifier = Modifier.size(24.dp),
                    color = Color(253, 241, 14, 255)
                )
                AndroidEnemy(
                    modifier = Modifier.size(24.dp),
                    color = Color(253, 241, 14, 255)
                )
            }
        }
    }
}

@Composable
fun AndroidRow(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AndroidEnemy(
            modifier = Modifier.size(64.dp),
            color = Color(253, 241, 14, 255)
        )
        AndroidEnemy(
            modifier = Modifier.size(64.dp),
            color = Color(253, 14, 14, 255)
        )
        AndroidEnemy(
            modifier = Modifier.size(64.dp),
            color = Color(30, 14, 253, 255)
        )
        AndroidEnemy(
            modifier = Modifier.size(64.dp),
            color = Color(253, 241, 14, 255)
        )
        AndroidEnemy(
            modifier = Modifier.size(64.dp),
            color = Color(125, 175, 0, 255)
        )
    }
}

@Composable
fun TextGameOver(modifier: Modifier = Modifier) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color(72, 72, 72, 255)),
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            "Press Start",
            color = Color(255, 255, 255),
            fontSize = 24.sp,
            fontFamily = FontFamily.Serif,
            modifier = Modifier.padding(vertical = 4.dp)
        )
    }
}

@Composable
fun GameOverScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(color = Color(0, 0, 0))
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            AndroidRow(modifier = Modifier.background(color = Color.Transparent))
        }
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "GAME OVER",
                color = Color(255, 255, 255),
                fontSize = 64.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

    }
}