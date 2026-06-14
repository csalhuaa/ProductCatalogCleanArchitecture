package com.example.recetarionacional.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetarionacional.domain.model.Product
import com.example.recetarionacional.domain.usecase.GetProductsUseCase
import com.example.recetarionacional.domain.usecase.ToggleProductFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductHomeViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val toggleProductFavoriteUseCase: ToggleProductFavoriteUseCase
) : ViewModel() {

    val products: StateFlow<List<Product>> = getProductsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleFavorite(id: String) {
        viewModelScope.launch {
            toggleProductFavoriteUseCase(id)
        }
    }
}
