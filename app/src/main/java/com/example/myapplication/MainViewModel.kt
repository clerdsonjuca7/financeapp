package com.example.myapplication

import androidx.lifecycle.ViewModel

class MainViewModel(
    val repository: MainRepository
): ViewModel() {
    constructor():this(MainRepository())
    fun loadData()=repository.items
}