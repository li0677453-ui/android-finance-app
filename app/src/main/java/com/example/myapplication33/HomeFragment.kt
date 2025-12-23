package com.example.myapplication33 // ⚠️ 保留你的包名

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels // 1. 记得导入这个
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication33.viewmodel.MainViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    // 拿到 ViewModel
    private val viewModel: MainViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // 1. 初始化 RecyclerView
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        val adapter = RecordAdapter()

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(context)

        // 2. 观察数据库数据变化 (LiveData)
        // 只要数据库一变，这里就会自动执行，刷新列表
        viewModel.allRecords.observe(viewLifecycleOwner, Observer { records ->
            adapter.submitList(records)
        })

        // 3. 悬浮按钮点击
        val fab = view.findViewById<FloatingActionButton>(R.id.fab_add)
        fab.setOnClickListener {
            val intent = Intent(activity, AddRecordActivity::class.java)
            startActivity(intent)
        }

        return view
    }
}