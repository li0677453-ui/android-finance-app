package com.example.myapplication33 // ⚠️ 保留你的包名

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication33.data.Record
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// ListAdapter 是 Google 推荐的高效列表适配器，自动计算数据差异刷新
class RecordAdapter : ListAdapter<Record, RecordAdapter.RecordViewHolder>(RecordDiffCallback()) {

    // 1. 创建每一行的视图
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecordViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_record, parent, false)
        return RecordViewHolder(view)
    }

    // 2. 绑定数据到视图上
    override fun onBindViewHolder(holder: RecordViewHolder, position: Int) {
        val record = getItem(position)
        holder.bind(record)
    }

    // 内部类：持有视图控件
    class RecordViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvCategory: TextView = itemView.findViewById(R.id.tvCategory)
        private val tvRemark: TextView = itemView.findViewById(R.id.tvRemark)
        private val tvAmount: TextView = itemView.findViewById(R.id.tvAmount)

        fun bind(record: Record) {
            tvCategory.text = record.category

            // 格式化时间
            val dateStr = SimpleDateFormat("MM-dd", Locale.getDefault()).format(Date(record.date))
            tvRemark.text = "${record.remark}  $dateStr"

            // 根据类型设置颜色和正负号 (2=支出, 1=收入)
            if (record.type == 2) {
                tvAmount.text = "-${record.amount}"
                tvAmount.setTextColor(Color.RED) // 支出红色
            } else {
                tvAmount.text = "+${record.amount}"
                tvAmount.setTextColor(Color.parseColor("#4CAF50")) // 收入绿色
            }
        }
    }

    // 比较器：判断数据是否发生变化，用于动画刷新
    class RecordDiffCallback : DiffUtil.ItemCallback<Record>() {
        override fun areItemsTheSame(oldItem: Record, newItem: Record): Boolean {
            return oldItem.id == newItem.id
        }
        override fun areContentsTheSame(oldItem: Record, newItem: Record): Boolean {
            return oldItem == newItem
        }
    }
}