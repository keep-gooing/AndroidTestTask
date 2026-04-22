package com.youarelaunched.challenge.ui.screen.vendors

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.youarelaunched.challenge.data.model.Vendor
import com.youarelaunched.challenge.data.repository.VendorsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class VendorsScreenState(
    val vendors: List<Vendor>? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

class VendorsVM(
    private val repository: VendorsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(VendorsScreenState(isLoading = true))
    val uiState: StateFlow<VendorsScreenState> = _uiState.asStateFlow()

    init {
        getVendors()
    }

    private fun getVendors() {
        viewModelScope.launch {
            try {
                val vendors = repository.getVendors()
                _uiState.value = VendorsScreenState(
                    vendors = vendors,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = VendorsScreenState(
                    error = e.message,
                    isLoading = false
                )
            }
        }
    }
}