/*
 * Copyright 2026 Bun Monyoudom
 * https://github.com/oudombun
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oudombun.starter.core.datastore

import android.content.Context
import androidx.datastore.core.CorruptionException
import androidx.datastore.core.DataStore
import androidx.datastore.core.FileStorage
import androidx.datastore.core.Serializer
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.dataStoreFile
import com.oudombun.starter.core.common.AppDispatchers
import com.oudombun.starter.core.common.Dispatcher
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class AppPreferences(
    val darkTheme: Boolean = false,
)

object AppPreferencesSerializer : Serializer<AppPreferences> {
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    override val defaultValue: AppPreferences = AppPreferences()

    override suspend fun readFrom(input: InputStream): AppPreferences {
        return try {
            val raw = input.readBytes().decodeToString()
            if (raw.isBlank()) defaultValue else json.decodeFromString(AppPreferences.serializer(), raw)
        } catch (e: SerializationException) {
            throw CorruptionException("Unable to deserialize AppPreferences", e)
        }
    }

    override suspend fun writeTo(t: AppPreferences, output: OutputStream) {
        output.write(json.encodeToString(AppPreferences.serializer(), t).encodeToByteArray())
    }
}

@Singleton
class AppPreferencesDataSource @Inject constructor(
    private val dataStore: DataStore<AppPreferences>,
) {
    val preferences: Flow<AppPreferences> = dataStore.data

    suspend fun update(transform: (AppPreferences) -> AppPreferences) {
        dataStore.updateData(transform)
    }
}

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

    @Provides
    @Singleton
    fun providesPreferencesDataStore(
        @ApplicationContext context: Context,
        @Dispatcher(AppDispatchers.IO) ioDispatcher: CoroutineDispatcher,
    ): DataStore<AppPreferences> {
        return DataStore.Builder(
            storage = FileStorage(
                serializer = AppPreferencesSerializer,
                produceFile = { context.dataStoreFile("app_preferences.json") },
            ),
            context = ioDispatcher + SupervisorJob(),
        )
            .setCorruptionHandler(ReplaceFileCorruptionHandler { AppPreferences() })
            .build()
    }
}
