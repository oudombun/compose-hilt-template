/*
 * Copyright 2026 Bun Monyoudom
 * https://github.com/oudombun
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oudombun.starter.core.database

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Upsert
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.Flow
import javax.inject.Singleton

@Entity(tableName = "sample_items")
data class SampleItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val subtitle: String,
)

@Dao
interface SampleItemDao {
    @Query("SELECT * FROM sample_items ORDER BY id DESC")
    fun observeItems(): Flow<List<SampleItemEntity>>

    @Upsert
    suspend fun upsertAll(items: List<SampleItemEntity>)

    @Upsert
    suspend fun upsert(item: SampleItemEntity): Long

    @Query("DELETE FROM sample_items WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Database(
    entities = [SampleItemEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class StarterDatabase : RoomDatabase() {
    abstract fun sampleItemDao(): SampleItemDao
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun providesDatabase(
        @ApplicationContext context: Context,
    ): StarterDatabase = Room.databaseBuilder(
        context,
        StarterDatabase::class.java,
        "starter.db",
    ).build()

    @Provides
    fun providesSampleItemDao(database: StarterDatabase): SampleItemDao {
        return database.sampleItemDao()
    }
}
