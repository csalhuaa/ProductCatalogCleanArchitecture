package com.example.recetarionacional.data.repository

import com.example.recetarionacional.domain.model.Product
import com.example.recetarionacional.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepositoryImpl @Inject constructor() : ProductRepository {

    private val _products = MutableStateFlow(
        listOf(
            Product(
                id = "p1",
                name = "Smartphone Pro Max",
                description = "Teléfono inteligente premium con pantalla OLED de 120Hz, cámara de 108 MP y batería de larga duración con carga ultrarrápida.",
                price = 999.99,
                category = "Electrónica",
                imageUrl = "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?auto=format&fit=crop&w=600&q=80"
            ),
            Product(
                id = "p2",
                name = "Auriculares Inalámbricos Noise Cancelling",
                description = "Auriculares supraaurales con cancelación activa de ruido híbrida, sonido de alta resolución y hasta 40 horas de autonomía.",
                price = 199.99,
                category = "Audio",
                imageUrl = "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=600&q=80"
            ),
            Product(
                id = "p3",
                name = "Smartwatch Fitness Tracker",
                description = "Reloj inteligente deportivo con monitor de ritmo cardíaco continuo, GPS integrado, monitoreo de sueño y sumergible hasta 50 metros.",
                price = 149.99,
                category = "Wearables",
                imageUrl = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=600&q=80"
            ),
            Product(
                id = "p4",
                name = "Zapatillas de Running Ultraligeras",
                description = "Calzado deportivo de alto rendimiento diseñado con amortiguación premium y malla transpirable para corredores exigentes.",
                price = 129.99,
                category = "Deportes",
                imageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?auto=format&fit=crop&w=600&q=80"
            ),
            Product(
                id = "p5",
                name = "Mochila Ergonómica Impermeable",
                description = "Mochila moderna para portátil de hasta 15.6 pulgadas con puerto de carga USB integrado, diseño antirrobo y materiales repelentes al agua.",
                price = 59.99,
                category = "Accesorios",
                imageUrl = "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?auto=format&fit=crop&w=600&q=80"
            ),
            Product(
                id = "p6",
                name = "Teclado Mecánico RGB",
                description = "Teclado gamer mecánico compacto con switches táctiles silenciosos, retroiluminación RGB personalizable y chasis de aluminio duradero.",
                price = 89.99,
                category = "Computación",
                imageUrl = "https://images.unsplash.com/photo-1587829741301-dc798b83add3?auto=format&fit=crop&w=600&q=80"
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
