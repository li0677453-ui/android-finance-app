package com.example.myapplication33 // ⚠️ 这一行保留你自己的！！

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // 加载布局
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // 找到悬浮按钮
        val fab = view.findViewById<FloatingActionButton>(R.id.fab_add)

        // 设置点击事件：跳转到记账页面 (AddRecordActivity)
        fab.setOnClickListener {
            // 这里还没创建 AddRecordActivity，先注释掉，或者是创建后再解开
            // val intent = Intent(activity, AddRecordActivity::class.java)
            // startActivity(intent)
        }

        return view
    }
}