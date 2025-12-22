package com.example.myapplication33.data // ⚠️ 包名

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordDao {
    // 插入一条记录
    @Insert
    suspend fun insertRecord(record: Record)

    // 删除一条记录
    @Delete
    suspend fun deleteRecord(record: Record)

    // 查询所有记录，按时间倒序排 (Flow 可以让页面实时刷新)
    @Query("SELECT * FROM record_table ORDER BY date DESC")
    fun getAllRecords(): Flow<List<Record>>

    // 统计支出总额 (用于后面画饼图)
    @Query("SELECT category, SUM(amount) as total FROM record_table WHERE type = 2 GROUP BY category")
    fun getExpenseStats(): Flow<List<ExpenseStat>>
}

// 这是一个小助手类，用来存统计结果
data class ExpenseStat(val category: String, val total: Double)