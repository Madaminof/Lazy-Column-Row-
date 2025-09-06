package com.example.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composeapp.R
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.filled.CameraAlt
import com.example.compose.model.User
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyRow


val users = listOf(
    User("Sardor Ochilov", "Seen 4h ago", R.drawable.ch2,false),
    User("Madina Karimova", "Online", R.drawable.ch2,true),
    User("Jasur Akbarov", "Seen yesterday", R.drawable.ch2,false),
    User("Samandar Madaminov", "Typing...", R.drawable.ch2,true),
    User("Dilnoza Abdullaeva", "Seen 2m ago", R.drawable.ch2,false),
    User("Dilnoza Abdullaeva", "Seen 2m ago", R.drawable.ch2,false),
    User("Dilnoza Abdullaeva", "Seen 2m ago", R.drawable.ch2,false),
    User("Dilnoza Abdullaeva", "Seen 2m ago", R.drawable.ch2,false),
    User("Dilnoza Abdullaeva", "Seen 2m ago", R.drawable.ch2,false),
    User("Dilnoza Abdullaeva", "Seen 2m ago", R.drawable.ch2,false),
    User("Dilnoza Abdullaeva", "Seen 2m ago", R.drawable.ch2,false),



    )


@Composable
fun ChatList(paddingValues: PaddingValues) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
    ) {
        StoryList()
        // 🔹 Tepada Messages / Requests
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Messages", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(text = "Requests", fontSize = 20.sp, color = Color.Blue)
        }

        // 🔹 Userlar ro‘yxati
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(users) { user ->
                ChatItem(
                    name = user.name,
                    time = user.time,
                    imageRes = user.imageRes,
                    onClick = {},
                    isOnline = user.isOnline
                )
            }
        }
    }
}



@Composable
fun ChatItem(
    name: String,
    time: String,
    imageRes: Int,
    modifier: Modifier = Modifier,
    isOnline: Boolean, // 🔥 qo‘shildi
    onClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }   // ✅ item bosilganda ishlaydi
            .padding(horizontal = 16.dp, vertical = 8.dp),


    verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Profil rasmi + badge
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(50.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = "Profile Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(
                            if (isOnline) Color.Green else Color.Black,
                            CircleShape)
                        .border(2.dp, Color.White, CircleShape)
                        .align(Alignment.BottomEnd)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(text = name, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Text(text = time, fontSize = 12.sp, color = Color.Gray)
            }
        }

        Icon(
            imageVector = Icons.Default.CameraAlt,
            contentDescription = "Camera",
            tint = Color.Gray,
            modifier = Modifier.size(24.dp)
        )
    }
}







@Composable
fun StoryList() {
    val stories = listOf("Sardor", "Madina", "Jasur", "Dilnoza", "Samandar")

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(stories) { name ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Rasm (profil rasmi)
                Image(
                    painter = painterResource(R.drawable.ch2),
                    contentDescription = "Story",
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .border(2.dp, Color.Red, CircleShape)
                )
                // Ism
                Text(text = name, fontSize = 14.sp)
            }
        }
    }
}

