package dev.wailin.amphibiansapp.ui.screens

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dev.wailin.amphibiansapp.AmphibiansApplication
import dev.wailin.amphibiansapp.data.AmphibiansRepository
import dev.wailin.amphibiansapp.network.Amphibian
import kotlinx.coroutines.launch

sealed interface AmphibiansUiState {
    data class Success(val items: List<Amphibian>) : AmphibiansUiState
    object Error : AmphibiansUiState
    object Loading : AmphibiansUiState
}

class AmphibiansViewModel(
    private val amphibiansRepository: AmphibiansRepository
) : ViewModel() {
    companion object {
        val factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application =
                    (this[AndroidViewModelFactory.APPLICATION_KEY] as AmphibiansApplication)
                val amphibiansRepository = application.container.amphibiansRepository
                AmphibiansViewModel(amphibiansRepository = amphibiansRepository)
            }
        }
    }

    var uiState: AmphibiansUiState by mutableStateOf(AmphibiansUiState.Loading)
        private set

    init {
        getAmphibians()
    }

    fun getAmphibians() {
        viewModelScope.launch {
            uiState = AmphibiansUiState.Loading

            uiState = try {
                AmphibiansUiState.Success(
                    items = amphibiansRepository.getAmphibians()
                )
            } catch (e: Exception) {
                Log.e("AmphibiansViewModel", "Error fetching amphibians", e)
                AmphibiansUiState.Error
            }
        }
    }
}