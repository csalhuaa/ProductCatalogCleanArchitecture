package com.example.recetarionacional.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetarionacional.domain.model.Product
import com.example.recetarionacional.domain.usecase.GetProductByIdUseCase
import com.example.recetarionacional.domain.usecase.ToggleProductFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val toggleProductFavoriteUseCase: ToggleProductFavoriteUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val productId: String? = savedStateHandle["productId"]

    val product: StateFlow<Product?> = if (productId != null) {
        getProductByIdUseCase(productId).stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
    } else {
        MutableStateFlow(null)
    }

    fun toggleFavorite() {
        productId?.let { id ->
            viewModelScope.launch {
                toggleProductFavoriteUseCase(id)
            }
        }
    }
}
