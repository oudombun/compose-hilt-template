/*
 * Copyright 2026 Bun Monyoudom
 * https://github.com/oudombun
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oudombun.starter.core.data

import androidx.compose.runtime.Immutable
import com.oudombun.starter.core.common.AppResult
import com.oudombun.starter.core.common.runCatchingResult
import com.oudombun.starter.core.database.SampleItemDao
import com.oudombun.starter.core.database.SampleItemEntity
import com.oudombun.starter.core.network.StarterApi
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Immutable
data class SampleItem(
    val id: Long = 0L,
    val title: String,
    val subtitle: String,
)

interface SampleRepository {
    fun observeItems(): Flow<List<SampleItem>>
    suspend fun addItem(title: String, subtitle: String)
    suspend fun deleteItem(id: Long)
    suspend fun syncFromNetwork(): AppResult<Unit>
}

@Singleton
class OfflineFirstSampleRepository @Inject constructor(
    private val sampleItemDao: SampleItemDao,
    private val starterApi: StarterApi,
) : SampleRepository {

    override fun observeItems(): Flow<List<SampleItem>> {
        return sampleItemDao.observeItems().map { entities ->
            entities.map { SampleItem(id = it.id, title = it.title, subtitle = it.subtitle) }
        }
    }

    override suspend fun addItem(title: String, subtitle: String) {
        sampleItemDao.upsert(SampleItemEntity(title = title, subtitle = subtitle))
    }

    override suspend fun deleteItem(id: Long) {
        sampleItemDao.deleteById(id)
    }

    override suspend fun syncFromNetwork(): AppResult<Unit> = runCatchingResult {
        val remote = starterApi.getItems()
        sampleItemDao.upsertAll(
            remote.map { SampleItemEntity(id = it.id, title = it.title, subtitle = it.subtitle) },
        )
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindsSampleRepository(
        impl: OfflineFirstSampleRepository,
    ): SampleRepository
}
