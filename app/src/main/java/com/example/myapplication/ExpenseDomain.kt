package com.example.myapplication

import android.os.Parcel
import android.os.Parcelable

data class ExpenseDomain(
    val title: String,
    val price: Double,
    val pic: String,
    val time: String
)