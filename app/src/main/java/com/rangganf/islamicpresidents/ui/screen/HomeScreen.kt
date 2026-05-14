package com.rangganf.islamicpresidents.ui.screen

import android.content.Context
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rangganf.islamicpresidents.di.Injection
import com.rangganf.islamicpresidents.model.IslamicPresident
import com.rangganf.islamicpresidents.ui.common.UiState
import com.rangganf.islamicpresidents.ui.viewmodel.HomeViewModel
import com.rangganf.islamicpresidents.ui.viewmodel.ViewModelFactory
import com.rangganf.islamicpresidents.R
import com.rangganf.islamicpresidents.ui.item.EmptyList
import com.rangganf.islamicpresidents.ui.item.IslamicPresidentItem

// Fungsi Composable untuk menampilkan layar utama aplikasi (HomeScreen)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    context: Context = LocalContext.current,
    viewModel: HomeViewModel = viewModel(
        factory = ViewModelFactory(Injection.presidentRepository(),context)
    ),
    navigateToDetail: (Int) -> Unit,
) {
    // Memperoleh query dari ViewModel
    val query by viewModel.query
    // Mengumpulkan state UI dari ViewModel sebagai state yang dapat diobservasi
    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { uiState ->
        when (uiState) {
            // Jika sedang dalam proses loading, lakukan pencarian berdasarkan query
            is UiState.Loading -> {
                viewModel.search(query)
            }

            // Jika sukses, tampilkan konten HomeContent dengan data yang diperlukan
            is UiState.Success -> {
                HomeContent(
                    query = query,
                    onQueryChange = viewModel::search,
                    listPresident = uiState.data,
                    onFavoriteIconClick = { id, newState ->
                        viewModel.updatePlayer(id, newState)
                    },
                    navigateToDetail = navigateToDetail
                )
            }

            // Tangani jika terjadi error
            is UiState.Error -> {}
        }
    }
}

// Fungsi Composable untuk menampilkan konten utama (HomeContent)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
    query: String,
    onQueryChange: (String) -> Unit,
    listPresident: List<IslamicPresident>,
    onFavoriteIconClick: (id: Int, newState: Boolean) -> Unit,
    navigateToDetail: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // Column digunakan untuk menyusun elemen secara vertikal
    Column {
        // Memanggil fungsi SearchBar untuk menampilkan bar pencarian
        SearchBar(
            query = query,
            onQueryChange = onQueryChange,
            onSearch = {},
            active = false,
            onActiveChange = {},
            leadingIcon = {
                // Menampilkan ikon pencarian
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            placeholder = {
                // Menampilkan teks placeholder pada SearchBar
                Text(stringResource(R.string.search_president))
            },
            shape = MaterialTheme.shapes.large,
            modifier = modifier
                .padding(16.dp)
                .fillMaxWidth()
                .heightIn(min = 48.dp)
        ) {
        }
        // Memeriksa apakah daftar presiden tidak kosong
        if (listPresident.isNotEmpty()) {
            // Memanggil fungsi ListPresident untuk menampilkan daftar presiden
            ListPresident(
                listPresident = listPresident,
                onFavoriteIconClick = onFavoriteIconClick,
                navigateToDetail = navigateToDetail,
            )
        } else {
            // Jika daftar presiden kosong, tampilkan komponen EmptyList
            EmptyList(
                warning = stringResource(R.string.empty_data),
            )
        }
    }
}

// Fungsi Composable untuk menampilkan daftar presiden (ListPresident)
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ListPresident(
    listPresident: List<IslamicPresident>,
    onFavoriteIconClick: (id: Int, newState: Boolean) -> Unit,
    navigateToDetail: (Int) -> Unit,
    contentPaddingTop: Dp = 0.dp
) {
    // LazyColumn digunakan untuk menampilkan daftar elemen secara lazy loading
    LazyColumn(
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            bottom = 16.dp,
            top = contentPaddingTop
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Menampilkan item presiden untuk setiap elemen pada daftar presiden
        items(listPresident, key = { it.id }) { item ->
            IslamicPresidentItem(
                id = item.id,
                name = item.name,
                photo = item.photo,
                isFavorite = item.isFavorite,
                onFavoriteIconClick = onFavoriteIconClick,
                // Menavigasi ke detail presiden saat item diklik
                modifier = Modifier
                    .animateItemPlacement(tween(durationMillis = 200))
                    .clickable { navigateToDetail(item.id) }
            )
        }
    }
}