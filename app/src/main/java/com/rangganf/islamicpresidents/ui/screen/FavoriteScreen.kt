package com.rangganf.islamicpresidents.ui.screen

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rangganf.islamicpresidents.di.Injection
import com.rangganf.islamicpresidents.model.IslamicPresident
import com.rangganf.islamicpresidents.ui.common.UiState
import com.rangganf.islamicpresidents.ui.viewmodel.FavoriteViewModel
import com.rangganf.islamicpresidents.ui.viewmodel.ViewModelFactory
import com.rangganf.islamicpresidents.R
import com.rangganf.islamicpresidents.ui.item.EmptyList

// Fungsi Composable untuk menampilkan FavoriteScreen
@Composable
fun FavoriteScreen(
    navigateToDetail: (Int) -> Unit,
    context: Context = LocalContext.current,
    viewModel: FavoriteViewModel = viewModel(
        factory = ViewModelFactory(Injection.presidentRepository(), context)
    )
) {
    viewModel.uiState.collectAsState(initial = UiState.Loading).value.let { uiState ->
        when (uiState) {
            is UiState.Loading -> {
                viewModel.getFavoritePresident()
            }

            is UiState.Success -> {
                // Memanggil fungsi FavoriteInfo dengan data yang diperlukan
                FavoriteInfo(
                    listPresident = uiState.data,
                    navigateToDetail = navigateToDetail,
                    onFavoriteIconClick = { id, newState ->
                        viewModel.updatePlayer(id, newState)
                    }
                )
            }

            is UiState.Error -> {}
        }
    }
}

// Fungsi Composable untuk menampilkan informasi daftar presiden favorit
@Composable
fun FavoriteInfo(
    listPresident: List<IslamicPresident>,
    navigateToDetail: (Int) -> Unit,
    onFavoriteIconClick: (id: Int, newState: Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Column digunakan untuk menyusun elemen secara vertikal
    Column(
        modifier = modifier
    ) {
        // Memeriksa apakah daftar presiden favorit tidak kosong
        if (listPresident.isNotEmpty()) {
            // Memanggil fungsi ListPresident untuk menampilkan daftar presiden
            ListPresident(
                listPresident = listPresident,
                onFavoriteIconClick = onFavoriteIconClick,
                contentPaddingTop = 16.dp,
                navigateToDetail = navigateToDetail
            )
        } else {
            // Jika daftar presiden favorit kosong, tampilkan komponen EmptyList
            EmptyList(
                warning = stringResource(R.string.empty_favorite)
            )
        }
    }
}
