package com.example.myapplication33 // ⚠️ 保留你的包名

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.myapplication33.network.NetworkClient
import kotlinx.coroutines.launch

class MineFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_mine, container, false)

        val tvResult = view.findViewById<TextView>(R.id.tvRateResult)
        val btnCheck = view.findViewById<Button>(R.id.btnCheckRate)

        btnCheck.setOnClickListener {
            tvResult.text = "正在查询中..."

            // 使用协程发起网络请求
            lifecycleScope.launch {
                try {
                    // 调用刚才写的 Retrofit 接口
                    val response = NetworkClient.api.getRates()

                    // 获取美元汇率
                    val usdRate = response.rates["USD"]

                    if (usdRate != null) {
                        tvResult.text = "日期: ${response.date}\n" +
                                "100 人民币 = ${100 * usdRate} 美元"
                    } else {
                        tvResult.text = "未找到美元汇率数据"
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    tvResult.text = "查询失败，请检查网络\n错误: ${e.message}"
                    Toast.makeText(context, "网络请求失败", Toast.LENGTH_SHORT).show()
                }
            }
        }


        // 1. 找到输入框和按钮
        val etBudget = view.findViewById<android.widget.EditText>(R.id.etBudget)
        val btnSaveBudget = view.findViewById<android.widget.Button>(R.id.btnSaveBudget)

        // 2. 读取之前保存的预算 (如果有的话)
        val prefs = requireContext().getSharedPreferences("app_prefs", android.content.Context.MODE_PRIVATE)
        val savedBudget = prefs.getFloat("monthly_budget", 0f)

        // 如果之前存过，就显示出来
        if (savedBudget > 0) {
            etBudget.setText(savedBudget.toString())
        }

        // 3. 点击保存按钮
        btnSaveBudget.setOnClickListener {
            val budgetStr = etBudget.text.toString()
            if (budgetStr.isNotEmpty()) {
                // 保存到手机本地存储 (SharedPreferences)
                prefs.edit().putFloat("monthly_budget", budgetStr.toFloat()).apply()
                android.widget.Toast.makeText(context, "预算已设置为 $budgetStr", android.widget.Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}