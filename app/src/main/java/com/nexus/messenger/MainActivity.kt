
package com.nexus.messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080B14)
private val CardColor = Color(0xFF171D29)
private val Accent = Color(0xFFB9A5FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NexusApp()
        }
    }
}

data class Chat(
    val name: String,
    val preview: String
)

data class Message(
    val text: String,
    val mine: Boolean
)

@Composable
fun NexusApp() {
    var selectedChat by remember { mutableStateOf<String?>(null) }
    var input by remember { mutableStateOf("") }

    val chats = remember {
        listOf(
            Chat("Александр", "Давай обсудим проект"),
            Chat("Мария", "Фото отправлено"),
            Chat("Рабочая группа", "Новые сообщения")
        )
    }

    val messages = remember {
        mutableStateMapOf<String, MutableList<Message>>()
    }

    val currentMessages = selectedChat?.let {
        messages.getOrPut(it) { mutableStateListOf() }
    }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                if (selectedChat == null) {
                    Text(
                        "NEXUS",
                        color = Color.White,
                        fontSize = 34.sp
                    )

                    Text(
                        "PRIVATE MESSENGER",
                        color = Accent,
                        fontSize = 13.sp
                    )

                    Spacer(Modifier.height(30.dp))

                    Text(
                        "Твои чаты",
                        color = Color.White,
                        fontSize = 24.sp
                    )

                    Spacer(Modifier.height(15.dp))

                    LazyColumn {
                        items(chats) { chat ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .clickable {
                                        selectedChat = chat.name
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = CardColor
                                ),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(18.dp)
                                ) {
                                    Text(
                                        chat.name,
                                        color = Color.White,
                                        fontSize = 18.sp
                                    )
                                    Spacer(Modifier.height(5.dp))
                                    Text(
                                        chat.preview,
                                        color = Color.LightGray
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "‹",
                            color = Accent,
                            fontSize = 32.sp,
                            modifier = Modifier.clickable {
                                selectedChat = null
                            }
                        )

                        Spacer(Modifier.width(15.dp))

                        Text(
                            selectedChat ?: "",
                            color = Color.White,
                            fontSize = 22.sp
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(currentMessages ?: emptyList()) { message ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement =
                                    if (message.mine) Arrangement.End
                                    else Arrangement.Start
                            ) {
                                Text(
                                    message.text,
                                    color = Color.White,
                                    modifier = Modifier
                                        .background(
                                            if (message.mine) Accent
                                            else CardColor,
                                            RoundedCornerShape(14.dp)
                                        )
                                        .padding(12.dp)
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                CardColor,
                                RoundedCornerShape(16.dp)
                            )
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BasicTextField(
                            value = input,
                            onValueChange = { input = it },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            textStyle = androidx.compose.ui.text.TextStyle(
                                color = Color.White,
                                fontSize = 16.sp
                            ),
                            decorationBox = { innerTextField ->
                                Box {
                                    if (input.isEmpty()) {
                                        Text(
                                            "Сообщение...",
                                            color = Color.Gray
                                        )
                                    }
                                    innerTextField()
                                }
                            }
                        )

                        Text(
                            "➤",
                            color = Accent,
                            fontSize = 24.sp,
                            modifier = Modifier.clickable {
                                if (input.isNotBlank()) {
                                    currentMessages?.add(
                                        Message(input.trim(), true)
                                    )
                                    input = ""
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
