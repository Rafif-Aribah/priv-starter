package com.example.priv_starter.feature.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.priv_starter.core.Route
import com.example.priv_starter.data.ApiRepository
import com.example.priv_starter.data.Post
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import retrofit2.HttpException

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val post: Post) : DetailUiState
    data object NotFound : DetailUiState
    data object Failed : DetailUiState
}

class DetailViewModel(
    handle: SavedStateHandle,
    private val repo: ApiRepository,
) : ViewModel() {
    private val id: Int = checkNotNull(handle[Route.Detail.ARG_ID])
    private val _state = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val state: StateFlow<DetailUiState> = _state.asStateFlow()

    init { load() }

    fun load() {
        _state.value = DetailUiState.Loading
        viewModelScope.launch {
            _state.value = try {
                DetailUiState.Success(repo.post(id))
            } catch (e: CancellationException) {
                throw e
            } catch (e: HttpException) {
                if (e.code() == 404) DetailUiState.NotFound else DetailUiState.Failed
            } catch (e: Exception) {
                DetailUiState.Failed
            }
        }
    }
}

val detailModule = module { viewModelOf(::DetailViewModel) }