package com.example.myapplication

import android.content.Intent
import android.os.Bundle

import android.view.WindowManager
import androidx.activity.viewModels

import androidx.appcompat.app.AppCompatActivity



import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {
    lateinit var binding: ActivityMain2Binding
    val mainViewModel: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )
        initRecyclerview()
        binding.home.setOnClickListener {startActivity(Intent(this, MainActivity3::class.java))
        }
    }

    private fun initRecyclerview() {
        binding.view1.layoutManager = LinearLayoutManager(
            this,
            LinearLayoutManager.VERTICAL,
            false
        )
        binding.view1.adapter = ExpenseListAdapter(
            mainViewModel.loadData()
        )
    }
}