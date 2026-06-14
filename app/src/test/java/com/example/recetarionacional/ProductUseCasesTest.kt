package com.example.recetarionacional

import com.example.recetarionacional.data.repository.FakeProductRepository
import com.example.recetarionacional.domain.usecase.GetProductByIdUseCase
import com.example.recetarionacional.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ProductUseCasesTest {

    @Test
    fun `GetProductsUseCase should return list of products from FakeProductRepository`() = runBlocking {
        // Arrange
        val repository = FakeProductRepository()
        val useCase = GetProductsUseCase(repository)

        // Act
        val products = useCase().first()

        // Assert
        assertEquals(2, products.size)
        assertEquals("fake_p1", products[0].id)
        assertEquals("Producto de Prueba 1", products[0].name)
    }

    @Test
    fun `GetProductByIdUseCase should return matching product from FakeProductRepository`() = runBlocking {
        // Arrange
        val repository = FakeProductRepository()
        val useCase = GetProductByIdUseCase(repository)

        // Act
        val product = useCase("fake_p2").first()

        // Assert
        assertNotNull(product)
        assertEquals("Producto de Prueba 2", product?.name)
    }

    @Test
    fun `GetProductByIdUseCase should return null if product not found`() = runBlocking {
        // Arrange
        val repository = FakeProductRepository()
        val useCase = GetProductByIdUseCase(repository)

        // Act
        val product = useCase("non_existing_id").first()

        // Assert
        assertNull(product)
    }
}
