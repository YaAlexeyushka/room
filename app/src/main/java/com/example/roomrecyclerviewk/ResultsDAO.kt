package com.example.roomrecyclerviewk

import androidx.room.*

@Dao
interface ResultsDao {
    @Query("SELECT * FROM results ORDER BY result DESC")
    fun getAll(): List<ResultEntity>

    @Insert
    fun insertAll(results: List<ResultEntity>)

    @Query("DELETE FROM results WHERE name LIKE '%' || :substring || '%'")
    fun deleteBySubstring(substring: String)

    @Query("SELECT COUNT(*) FROM results")
    fun getCount(): Int

    @Query("SELECT COALESCE(SUM(result), 0) FROM results")
    fun getTotalCapitalization(): Long

    @Query("SELECT COUNT(*) FROM results WHERE result > (SELECT AVG(result) FROM results)")
    fun getCountAboveAverage(): Int

    @Query("SELECT COUNT(*) FROM results WHERE name < 'А'")
    fun getEnglishCount(): Int

    @Query("SELECT name FROM results WHERE result = (SELECT MAX(result) FROM results) ORDER BY name ASC LIMIT 1")
    fun getMaxCapitalizationName(): String?

    @Query("SELECT name FROM results WHERE LENGTH(name) = (SELECT MAX(LENGTH(name)) FROM results) ORDER BY name ASC LIMIT 1")
    fun getLongestName(): String?
}
