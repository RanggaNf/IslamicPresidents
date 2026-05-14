package com.rangganf.islamicpresidents.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rangganf.islamicpresidents.R

// Fungsi Composable yang menampilkan informasi tentang pengembang aplikasi
@Composable
fun AboutScreen(modifier: Modifier = Modifier) {
    // Inisialisasi resource gambar, nama, dan email
    val photo = painterResource(R.drawable.profile)
    val name = "Mohamad Rangga Nur Faizin"
    val email = "mohammad.rangga.n.f@gmail.com"

    // Tampilan utama menggunakan Box untuk menempatkan komponen secara bersarang
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        // Column digunakan untuk menyusun elemen secara vertikal
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
        ) {
            // Box dengan Image sebagai foto pengembang
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
                    .align(Alignment.CenterHorizontally)
            ) {
                Image(
                    painter = photo,
                    contentDescription = "about_photo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
            }
            // Spacer untuk memberi jarak antar elemen
            Spacer(modifier = Modifier.height(24.dp))
            // Text menampilkan nama pengembang dengan gaya tertentu
            Text(
                text = name,
                color = Color.Black,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            // Spacer untuk memberi jarak antar elemen
            Spacer(modifier = Modifier.height(8.dp))
            // Text menampilkan email pengembang
            Text(
                text = email,
                color = Color.Black,
                fontSize = 16.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}
