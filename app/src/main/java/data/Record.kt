package com.example.myapplication33.data // ⚠️ 确保这里是你自己的包名

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "record_table") // 定义表名为 record_table
data class Record(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,             // 主键 ID，自动生成

    val amount: Double,          // 金额
    val type: Int,               // 类型：1=收入，2=支出
    val category: String,        // 分类：吃饭、交通等
    val remark: String?,         // 备注 (可以为空)
    val date: Long               // 时间：存毫秒数
)