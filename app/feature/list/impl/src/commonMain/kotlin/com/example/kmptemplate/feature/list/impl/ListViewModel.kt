package com.example.kmptemplate.feature.list.impl

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kmptemplate.core.data.repository.ItemRepository
import com.example.kmptemplate.core.model.Item
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ListUiState(
    val items: List<Item> = emptyList(),
    val isLoading: Boolean = true,
)

class ListViewModel(
    private val repository: ItemRepository,
) : ViewModel() {

    val uiState: StateFlow<ListUiState> =
        repository.observeItems()
            .map { ListUiState(items = it, isLoading = false) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = ListUiState(),
            )

    init {
        // 앱 시작 시 동기화는 DataSyncInitializer가 담당하지만,
        // 화면 진입 시에도 신선도를 보장한다 (TTL 만료 시에만 네트워크 요청).
        viewModelScope.launch { repository.syncIfStale() }
    }
}
