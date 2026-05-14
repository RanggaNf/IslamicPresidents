package com.rangganf.islamicpresidents.model

data class IslamicPresident (
    val id: Int,
    val name: String,
    val description: String,
    val period: String,
    val photo: Int,
    val isFavorite: Boolean = false
)
