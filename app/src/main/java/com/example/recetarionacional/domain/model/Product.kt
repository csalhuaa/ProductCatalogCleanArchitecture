package com.example.recetarionacional.domain.model

data class Product(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val imageUrl: String,
    val isFavorite: Boolean = false
)
