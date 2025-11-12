package id.antasari.p6minda_230104040209.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DiaryDao {

    @Insert
    suspend fun insert(entry: DiaryEntry)

    @Update
    suspend fun update(entry: DiaryEntry)

    @Delete
    suspend fun delete(entry: DiaryEntry)

    @Query("SELECT * FROM diary_entries ORDER BY timestamp DESC")
    suspend fun getAll(): List<DiaryEntry>

    @Query("SELECT * FROM diary_entries WHERE id = :entryId LIMIT 1")
    suspend fun getById(entryId: Int): DiaryEntry?

    // 🔥 Tambahan untuk real-time update di HomeScreen (Flow)
    @Query("SELECT * FROM diary_entries ORDER BY timestamp DESC")
    fun getAllFlow(): Flow<List<DiaryEntry>>
}
