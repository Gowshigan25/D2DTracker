package com.d2dtracker.data.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.d2dtracker.data.database.entities.JournalEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface JournalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: JournalEntry): Long

    @Update
    suspend fun updateEntry(entry: JournalEntry)

    @Delete
    suspend fun deleteEntry(entry: JournalEntry)

    @Query("SELECT * FROM journal_entries WHERE id = :id")
    suspend fun getEntryById(id: Long): JournalEntry?

    @Query("SELECT * FROM journal_entries WHERE dateMs = :dateMs LIMIT 1")
    suspend fun getEntryByDate(dateMs: Long): JournalEntry?

    @Query("SELECT * FROM journal_entries WHERE dateMs BETWEEN :startMs AND :endMs ORDER BY dateMs DESC")
    fun getEntriesByDateRange(startMs: Long, endMs: Long): Flow<List<JournalEntry>>

    @Query("SELECT * FROM journal_entries ORDER BY dateMs DESC")
    fun getAllEntries(): Flow<List<JournalEntry>>

    @Query("SELECT * FROM journal_entries WHERE mood = :mood ORDER BY dateMs DESC")
    fun getEntriesByMood(mood: String): Flow<List<JournalEntry>>

    @Query("SELECT * FROM journal_entries WHERE content LIKE '%' || :query || '%' OR title LIKE '%' || :query || '%' ORDER BY dateMs DESC")
    fun searchEntries(query: String): Flow<List<JournalEntry>>

    @Query("SELECT * FROM journal_entries ORDER BY dateMs DESC LIMIT :limit")
    fun getRecentEntries(limit: Int = 10): Flow<List<JournalEntry>>
}
