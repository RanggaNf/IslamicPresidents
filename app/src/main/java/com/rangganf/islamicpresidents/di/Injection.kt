package com.rangganf.islamicpresidents.di

import com.rangganf.islamicpresidents.data.PresRepository

// Object Injection untuk menyediakan instance dari PresRepository
object Injection {

    // Fungsi untuk mendapatkan instance PresRepository
    fun presidentRepository(): PresRepository {
        return PresRepository.getInstance()
    }
}
