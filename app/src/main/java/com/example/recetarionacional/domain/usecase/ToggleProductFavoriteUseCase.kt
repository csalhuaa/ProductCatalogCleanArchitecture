package com.example.recetarionacional.domain.usecase

import com.example.recetarionacional.domain.repository.ProductRepository
import javax.inject.Inject

class ToggleProductFavoriteUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: String) {
        repository.toggleFavorite(id)
    }
}
