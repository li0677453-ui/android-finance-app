package com.example.myapplication33.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.myapplication33.data.AppDatabase
import com.example.myapplication33.data.Record
import kotlinx.coroutines.launch

// 继承 AndroidViewModel 因为我们需要 Application Context 来获取数据库
class MainViewModel(application: Application) : AndroidViewModel(application) {

    // 获取数据库的操作接口 (Dao)
    private val recordDao = AppDatabase.getDatabase(application).recordDao()

    // 1. 获取所有记录 (转换成 LiveData，界面可以直接观察它，数据变了界面自动刷新)
    val allRecords: LiveData<List<Record>> = recordDao.getAllRecords().asLiveData()

    // 2. 插入记录的函数 (使用协程 viewModelScope，在后台线程执行)
    fun insertRecord(record: Record) {
        viewModelScope.launch {
            recordDao.insertRecord(record)
        }
    }

    // 3. 删除记录
    fun deleteRecord(record: Record) {
        viewModelScope.launch {
            recordDao.deleteRecord(record)
        }
    }
    val expenseStats: LiveData<List<com.example.myapplication33.data.ExpenseStat>> = recordDao.getExpenseStats().asLiveData()
    // 4. 获取统计数据 (用于图表)
    // 这里我们简单起见，先把 Flow 转 LiveData
    // 实际项目中可能需要在 Fragment 里去 collect flow，但 LiveData 对新手更友好
    // 注意：这里需要我们在 Dao 里把 getExpenseStats 返回值改成 Flow<List<ExpenseStat>> 配合
    // 如果你 Dao 里写的是 suspend fun List... 那这里暂时不用 LiveData，后面再处理
}