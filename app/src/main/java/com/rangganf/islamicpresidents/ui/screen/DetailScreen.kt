package com.rangganf.islamicpresidents.ui.screen

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rangganf.islamicpresidents.di.Injection
import com.rangganf.islamicpresidents.ui.common.UiState
import com.rangganf.islamicpresidents.R
import com.rangganf.islamicpresidents.ui.viewmodel.DetailViewModel
import com.rangganf.islamicpresidents.ui.viewmodel.ViewModelFactory

// Fungsi Composable untuk menampilkan DetailScreen
@Composable
fun DetailScreen(
    presidentId: Int,
    navigateBack: () -> Unit,
    context: Context = LocalContext.current,
    viewModel: DetailViewModel = viewModel(
        factory = ViewModelFactory(Injection.presidentRepository(), context)
    )
) {
    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { uiState ->
        when (uiState) {
            is UiState.Loading -> {
                viewModel.getPresidentById(presidentId)
            }

            is UiState.Success -> {
                val data = uiState.data
                // Memanggil fungsi DetailInfo dengan data yang diperlukan
                DetailInfo(
                    id = data.id,
                    photo = data.photo,
                    name = data.name,
                    description = data.description,
                    periodeDate = data.period,
                    isFavorite = data.isFavorite,
                    navigateBack = navigateBack,
                    onFavoriteButtonClick = { id, state ->
                        viewModel.updatePlayer(id, state)
                    }
                )
            }

            is UiState.Error -> {}
        }
    }
}

// Fungsi Composable untuk menampilkan informasi detail tentang presiden
@Composable
fun DetailInfo(
    id: Int,
    name: String,
    @DrawableRes photo: Int,
    description: String,
    periodeDate: String,
    isFavorite: Boolean,
    navigateBack: () -> Unit,
    onFavoriteButtonClick: (id: Int, state: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    // Box digunakan sebagai kontainer utama
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Column digunakan untuk menyusun elemen secara vertikal
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(bottom = 16.dp)
        ) {
            // Image menampilkan foto presiden
            Image(
                painter = painterResource(photo),
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            // Text menampilkan nama presiden
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
            // Divider sebagai pemisah antar elemen
            Divider(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp))
            // Text menampilkan periode kepemimpinan
            Text(
                text = periodeDate,
                fontSize = 16.sp,
                lineHeight = 28.sp,
                fontWeight = FontWeight.SemiBold,
                fontStyle = FontStyle.Italic,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            // Text menampilkan deskripsi presiden
            Text(
                text = description,
                fontSize = 16.sp,
                lineHeight = 28.sp,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
        // IconButton untuk kembali ke halaman sebelumnya
        IconButton(
            onClick = navigateBack,
            modifier = Modifier
                .padding(start = 16.dp, top = 8.dp)
                .align(Alignment.TopStart)
                .clip(CircleShape)
                .size(36.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = stringResource(R.string.back),
            )
        }
        // FloatingActionButton untuk menandai sebagai favorit
        FloatingActionButton(
            onClick = {
                onFavoriteButtonClick(id, isFavorite)
            },
            modifier = Modifier
                .padding(end = 16.dp, bottom = 16.dp)
                .align(Alignment.BottomEnd)
                .clip(CircleShape)
                .size(48.dp)
                .background(MaterialTheme.colorScheme.onPrimaryContainer)
        ) {
            Icon(
                imageVector = if (!isFavorite) Icons.Default.FavoriteBorder else Icons.Default.Favorite,
                contentDescription = if (!isFavorite) stringResource(R.string.add_favorite) else stringResource(
                    R.string.delete_favorite
                ),
                tint = if (!isFavorite) Color.Black else MaterialTheme.colorScheme.primary
            )
        }
    }
}
