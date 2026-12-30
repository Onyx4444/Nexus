package com.nexus.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NexusScreen()
        }
    }
}

@Composable
fun NexusScreen() {
    val background = Color(0xFF080B14)
    val accent = Color(0xFFB9A5FF)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(22.dp)
        ) {
            Text(
                "NEXUS",
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge
            )

            Text(
                "PRIVATE MESSENGER",
                color = Color.Gray
            )

            Spacer(Modifier.height(35.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF202438)
                ),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text(
                        "🔐 NEXUS PRIVATE",
                        color = accent
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        "Ваше общение. Ваша приватность.",
                        color = Color.White
                    )

                    Text(
                        "Защищённое пространство общения",
                        color = Color.LightGray
                    )
                }
            }

            Spacer(Modifier.height(30.dp))

            Text(
                "Сообщения",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.height(15.dp))

            ChatCard("Александр", "Давай созвонимся вечером")
            ChatCard("Мария", "Фото отправлено")
            ChatCard("Рабочая группа", "Новое сообщение")

            Spacer(Modifier.weight(1f))

            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accent
                )
            ) {
                Text("НАЧАТЬ ОБЩЕНИЕ", color = background)
            }
        }
    }
}

@Composable
fun ChatCard(name: String, message: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF171D2C)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(name, color = Color.White)
            Text(message, color = Color.LightGray)
        }
    }
}
