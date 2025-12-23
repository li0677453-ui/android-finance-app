package com.example.myapplication33 // ⚠️ 保留你的包名

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication33.data.Record
import com.example.myapplication33.viewmodel.MainViewModel
import com.google.android.material.textfield.TextInputEditText

class AddRecordActivity : AppCompatActivity() {

    // 拿到 ViewModel 用来操作数据库
    // 注意：这里需要导入 androidx.activity.viewModels，如果爆红按 Alt+Enter 导入
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_record)

        val etAmount = findViewById<TextInputEditText>(R.id.etAmount)
        val etCategory = findViewById<TextInputEditText>(R.id.etCategory)
        val etRemark = findViewById<TextInputEditText>(R.id.etRemark)
        val rbExpense = findViewById<RadioButton>(R.id.rbExpense)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val amountStr = etAmount.text.toString()
            val category = etCategory.text.toString()
            val remark = etRemark.text.toString()

            // 1. 简单的非空校验
            if (amountStr.isEmpty()) {
                Toast.makeText(this, "请输入金额", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (category.isEmpty()) {
                Toast.makeText(this, "请输入分类", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. 准备数据
            val type = if (rbExpense.isChecked) 2 else 1 // 2=支出, 1=收入
            val record = Record(
                amount = amountStr.toDouble(),
                type = type,
                category = category,
                remark = remark,
                date = System.currentTimeMillis()
            )

            // 3. 保存到数据库
            viewModel.insertRecord(record)

            // 4. 提示并关闭页面
            Toast.makeText(this, "记账成功！", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}