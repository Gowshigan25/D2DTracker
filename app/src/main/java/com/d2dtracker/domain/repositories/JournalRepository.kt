package com.d2dtracker.domain.repositories

import com.d2dtracker.data.database.daos.JournalDao
import com.d2dtracker.data.database.entities.JournalEntry
import kotlinx.coroutines.flow.Flow

class JournalRepository(private val journalDao: JournalDao) {

    suspend fun addEntry(entry: JournalEntry) {
        journalDao.insertEntry(entry)
    }

    suspend fun updateEntry(entry: JournalEntry) {
        journalDao.updateEntry(entry)
    }

    suspend fun deleteEntry(entry: JournalEntry) {
        journalDao.deleteEntry(entry)
    }

    suspend fun getEntryByDate(dateMs: Long): JournalEntry? =
        journalDao.getEntryByDate(dateMs)

    fun getAllEntries(): Flow<List<JournalEntry>> = journalDao.getAllEntries()

    fun getEntriesByDateRange(startMs: Long, endMs: Long): Flow<List<JournalEntry>> =
        journalDao.getEntriesByDateRange(startMs, endMs)

    fun searchEntries(query: String): Flow<List<JournalEntry>> =
        journalDao.searchEntries(query)

    fun getEntriesByMood(mood: String): Flow<List<JournalEntry>> =
        journalDao.getEntriesByMood(mood)

    fun getRecentEntries(limit: Int = 10): Flow<List<JournalEntry>> =
        journalDao.getRecentEntries(limit)
}
