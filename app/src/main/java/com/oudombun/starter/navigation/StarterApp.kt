/*
 * Copyright 2026 Bun Monyoudom
 * https://github.com/oudombun
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oudombun.starter.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.oudombun.starter.feature.detail.DetailScreen
import com.oudombun.starter.feature.home.HomeRoute
import kotlinx.serialization.Serializable

sealed interface StarterRoute : NavKey {
    @Serializable
    data object Home : StarterRoute

    @Serializable
    data class Detail(val itemId: Long, val title: String) : StarterRoute
}

@Composable
fun StarterApp(
    modifier: Modifier = Modifier,
) {
    val backStack = rememberNavBackStack(StarterRoute.Home)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<StarterRoute.Home> {
                HomeRoute(
                    onOpenDetail = { item ->
                        backStack.add(StarterRoute.Detail(itemId = item.id, title = item.title))
                    },
                )
            }
            entry<StarterRoute.Detail> { route ->
                DetailScreen(
                    itemId = route.itemId,
                    title = route.title,
                    onBack = {
                        if (backStack.size > 1) {
                            backStack.removeLastOrNull()
                        }
                    },
                )
            }
        },
        modifier = modifier.fillMaxSize(),
    )
}
