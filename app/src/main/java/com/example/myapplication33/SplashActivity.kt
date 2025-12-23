package com.example.myapplication33

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // 协程倒计时 3 秒
        lifecycleScope.launch {
            delay(3000)
            // 跳转到主页
            startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            finish()
        }
    }
}