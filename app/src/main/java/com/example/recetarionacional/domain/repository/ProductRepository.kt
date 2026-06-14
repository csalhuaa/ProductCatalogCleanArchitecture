package com.example.recetarionacional.domain.repository

import com.example.recetarionacional.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<Product>>
    fun getProductById(id: String): Flow<Product?>
    suspend fun toggleFavorite(id: String)
}
