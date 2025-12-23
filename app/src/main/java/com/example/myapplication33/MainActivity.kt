package com.example.myapplication33 // ⚠️ 这一行保留你自己的包名！！

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 初始化 Fragments
        val homeFragment = HomeFragment()
        val chartFragment = ChartFragment()
        val mineFragment = MineFragment()

        // 默认显示 HomeFragment
        setCurrentFragment(homeFragment)

        // 找到底部导航栏
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // 设置点击监听器
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> setCurrentFragment(homeFragment)
                R.id.nav_chart -> setCurrentFragment(chartFragment)
                R.id.nav_mine -> setCurrentFragment(mineFragment)
            }
            true
        }
    }

    // 切换 Fragment 的辅助方法
    private fun setCurrentFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fragment_container, fragment)
            commit()
        }
    }
}