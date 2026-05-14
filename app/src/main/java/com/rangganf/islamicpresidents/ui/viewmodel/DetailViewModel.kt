package com.rangganf.islamicpresidents.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rangganf.islamicpresidents.data.PresRepository
import com.rangganf.islamicpresidents.model.IslamicPresident
import com.rangganf.islamicpresidents.ui.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailViewModel(

    private val repository: PresRepository,
    private val context: Context
) : ViewModel() {

    private val _uiState: MutableStateFlow<UiState<IslamicPresident>> = MutableStateFlow(UiState.Loading)

    val uiState: StateFlow<UiState<IslamicPresident>> get() = _uiState

    fun getPresidentById(id: Int) = viewModelScope.launch {
        _uiState.value = UiState.Loading
        _uiState.value = UiState.Success(repository.getPresidentById(id))
    }

    fun updatePlayer(id: Int, newState: Boolean) = viewModelScope.launch {
        repository.updatePresident(id, !newState)
            .collect { isUpdated ->
                if (isUpdated) {
                    getPresidentById(id)
                    saveFavoritesToSharedPreferences(id, !newState)
                }
            }
    }

    private fun saveFavoritesToSharedPreferences(id: Int, newState: Boolean) {
        val sharedPreferences =
            context.getSharedPreferences("favorites", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putBoolean(id.toString(), newState)
        editor.apply()
    }
}