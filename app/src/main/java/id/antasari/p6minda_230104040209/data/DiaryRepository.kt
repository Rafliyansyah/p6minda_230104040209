package id.antasari.p6minda_230104040209.data

import kotlinx.coroutines.flow.Flow

class DiaryRepository(private val dao: DiaryDao) {

    suspend fun addEntry(
        title: String,
        content: String,
        mood: String
    ) {
        val entry = DiaryEntry(
            title = title,
            content = content,
            mood = mood,
            timestamp = System.currentTimeMillis()
        )
        dao.insert(entry)
    }

    suspend fun allEntries(): List<DiaryEntry> = dao.getAll()

    suspend fun getEntryById(id: Int): DiaryEntry? = dao.getById(id)

    suspend fun remove(entry: DiaryEntry) = dao.delete(entry)

    suspend fun edit(entry: DiaryEntry) = dao.update(entry)

    // 🆕 Tambahan untuk HomeScreen (real-time data)
    fun getAllFlow(): Flow<List<DiaryEntry>> = dao.getAllFlow()
}
