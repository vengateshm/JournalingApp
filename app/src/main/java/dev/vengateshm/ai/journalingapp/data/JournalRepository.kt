package dev.vengateshm.ai.journalingapp.data

import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    fun getAllEntries(): Flow<List<JournalEntry>>
    suspend fun insertEntry(entry: JournalEntry)
    suspend fun updateEntry(entry: JournalEntry)
    suspend fun deleteEntry(entry: JournalEntry)
    suspend fun getEntryById(id: Long): JournalEntry?
}

class JournalRepositoryImpl(private val journalDao: JournalDao) : JournalRepository {
    override fun getAllEntries(): Flow<List<JournalEntry>> = journalDao.getAllEntries()
    override suspend fun insertEntry(entry: JournalEntry) = journalDao.insertEntry(entry)
    override suspend fun updateEntry(entry: JournalEntry) = journalDao.updateEntry(entry)
    override suspend fun deleteEntry(entry: JournalEntry) = journalDao.deleteEntry(entry)
    override suspend fun getEntryById(id: Long): JournalEntry? = journalDao.getEntryById(id)
}
