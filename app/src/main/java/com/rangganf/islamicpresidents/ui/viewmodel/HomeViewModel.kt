package com.rangganf.islamicpresidents.ui.viewmodel

import android.content.Context
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rangganf.islamicpresidents.data.PresRepository
import com.rangganf.islamicpresidents.model.IslamicPresident
import com.rangganf.islamicpresidents.ui.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: PresRepository,
    private val context: Context
) : ViewModel() {

    private val _uiState: MutableStateFlow<UiState<List<IslamicPresident>>> =
        MutableStateFlow(UiState.Loading)

    val uiState: StateFlow<UiState<List<IslamicPresident>>> get() = _uiState

    private val _query = mutableStateOf("")

    val query: State<String> get() = _query

    fun search(newQuery: String) = viewModelScope.launch {
        _query.value = newQuery
        repository.searchPresident(_query.value)
            .catch {
                _uiState.value = UiState.Error(it.message.toString())
            }
            .collect {
                _uiState.value = UiState.Success(it)
            }
    }

    fun updatePlayer(id: Int, newState: Boolean) = viewModelScope.launch {
        repository.updatePresident(id, newState)
            .collect { isUpdated ->
                if (isUpdated) {
                    search(_query.value)
                    saveFavoritesToSharedPreferences(id, newState)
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