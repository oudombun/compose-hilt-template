/*
 * Copyright 2026 Bun Monyoudom
 * https://github.com/oudombun
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oudombun.starter.feature.home

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oudombun.starter.core.data.SampleItem
import com.oudombun.starter.core.data.SampleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@Immutable
data class HomeUiState(
    val items: List<SampleItem> = emptyList(),
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val sampleRepository: SampleRepository,
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = sampleRepository.observeItems()
        .map { HomeUiState(items = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = HomeUiState(),
        )

    fun addSampleItem() {
        viewModelScope.launch {
            val nextNumber = uiState.value.items.size + 1
            sampleRepository.addItem(
                title = "Item #$nextNumber",
                subtitle = "Stored locally with Room",
            )
        }
    }

    fun deleteItem(id: Long) {
        viewModelScope.launch {
            sampleRepository.deleteItem(id)
        }
    }
}
