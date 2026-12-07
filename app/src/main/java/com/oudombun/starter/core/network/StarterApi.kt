/*
 * Copyright 2026 Bun Monyoudom
 * https://github.com/oudombun
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oudombun.starter.core.network

import kotlinx.serialization.Serializable
import retrofit2.http.GET

@Serializable
data class SampleItemDto(
    val id: Long,
    val title: String,
    val subtitle: String = "",
)

interface StarterApi {
    @GET("items")
    suspend fun getItems(): List<SampleItemDto>
}
