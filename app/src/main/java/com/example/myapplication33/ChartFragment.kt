package com.example.myapplication33 // ⚠️ 保留你的包名

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.myapplication33.viewmodel.MainViewModel
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate

class ChartFragment : Fragment() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_chart, container, false)
        val pieChart = view.findViewById<PieChart>(R.id.pieChart)

        // 观察统计数据
        viewModel.expenseStats.observe(viewLifecycleOwner) { stats ->
            // 如果没有数据，就不画了
            if (stats.isEmpty()) return@observe

            // 1. 准备数据点
            val entries = ArrayList<PieEntry>()
            for (stat in stats) {
                // stat.total 是 double，转成 float
                entries.add(PieEntry(stat.total.toFloat(), stat.category))
            }

            // 2. 设置样式
            val dataSet = PieDataSet(entries, "")
            dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList() // 使用多彩颜色
            dataSet.valueTextSize = 16f
            dataSet.valueTextColor = Color.WHITE

            // 3. 填充数据
            val data = PieData(dataSet)
            pieChart.data = data

            // 4. 美化图表
            pieChart.description.isEnabled = false // 不显示描述
            pieChart.centerText = "总支出"
            pieChart.setCenterTextSize(20f)
            pieChart.animateY(1000) // 动画效果
            pieChart.invalidate() // 刷新显示
        }

        return view
    }
}