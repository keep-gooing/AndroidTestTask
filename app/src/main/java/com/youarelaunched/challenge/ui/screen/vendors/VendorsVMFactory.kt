package com.youarelaunched.challenge.ui.screen.vendors

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.youarelaunched.challenge.data.repository.VendorsRepository

class VendorsVMFactory(
    private val repository: VendorsRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return VendorsVM(repository) as T
    }
}
