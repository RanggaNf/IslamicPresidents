package com.rangganf.islamicpresidents.data

import com.rangganf.islamicpresidents.model.IslamicPresident
import com.rangganf.islamicpresidents.model.IslamicPresidentsData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf

class PresRepository {

    // Daftar sementara untuk menyimpan data presiden
    private val dummyPresident = mutableListOf<IslamicPresident>()

    init {
        // Mengisi dummyPresident jika masih kosong
        if (dummyPresident.isEmpty()) {
            IslamicPresidentsData.presidents.forEach {
                dummyPresident.add(it)
            }
        }
    }

    // Mendapatkan data presiden berdasarkan ID
    fun getPresidentById(androVerId: Int): IslamicPresident {
        return dummyPresident.first {
            it.id == androVerId
        }
    }

    // Mendapatkan daftar presiden yang disukai
    fun getFavoritePresident(): Flow<List<IslamicPresident>> {
        return flowOf(dummyPresident.filter { it.isFavorite })
    }

    // Mencari presiden berdasarkan query
    fun searchPresident(query: String): Flow<List<IslamicPresident>> = flow {
        val data = dummyPresident.filter {
            it.name.contains(query, ignoreCase = true)
        }
        emit(data)
    }

    // Memperbarui status presiden yang disukai
    fun updatePresident(presidentId: Int, newState: Boolean): Flow<Boolean> {
        val index = dummyPresident.indexOfFirst { it.id == presidentId }
        val result = if (index >= 0) {
            val islamicPresident = dummyPresident[index]
            dummyPresident[index] = islamicPresident.copy(isFavorite = newState)
            true
        } else {
            false
        }
        return flowOf(result)
    }

    companion object {
        @Volatile
        private var INSTANCE: PresRepository? = null

        // Mendapatkan instance dari PresRepository
        fun getInstance(): PresRepository {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: PresRepository().also { INSTANCE = it }
            }
        }
    }
}
