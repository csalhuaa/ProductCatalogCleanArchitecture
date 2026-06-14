package com.example.recetarionacional.data.repository

import com.example.recetarionacional.domain.model.Product
import com.example.recetarionacional.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FakeProductRepository @Inject constructor() : ProductRepository {

    private val _products = MutableStateFlow(
        listOf(
            Product(
                id = "fake_p1",
                name = "Producto de Prueba 1",
                description = "Descripción de prueba para el producto 1.",
                price = 19.99,
                category = "Pruebas",
                imageUrl = "placeholder_fake_p1",
                isFavorite = false
            ),
            Product(
                id = "fake_p2",
                name = "Producto de Prueba 2",
                description = "Descripción de prueba para el producto 2.",
                price = 29.99,
                category = "Pruebas",
                imageUrl = "placeholder_fake_p2",
                isFavorite = true
            )
        )
    )

    override fun getProducts(): Flow<List<Product>> = _products

    override fun getProductById(id: String): Flow<Product?> {
        return _products.map { list -> list.find { it.id == id } }
    }

    override suspend fun toggleFavorite(id: String) {
        val updatedList = _products.value.map { product ->
            if (product.id == id) {
                product.copy(isFavorite = !product.isFavorite)
            } else {
                product
            }
        }
        _products.value = updatedList
    }
}
