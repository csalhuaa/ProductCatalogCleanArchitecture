package com.example.recetarionacional.domain.usecase

import com.example.recetarionacional.domain.model.Product
import com.example.recetarionacional.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductByIdUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(id: String): Flow<Product?> {
        return repository.getProductById(id)
    }
}
