package com.example.menu_app.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class OrderItem(
    val name: String,
    val price: Double,
    @DrawableRes val imageRes: Int,
    @StringRes val descriptionRes: Int,
    var quantity: Int = 1
)


data class OrderUiState(
    val items: List<OrderItem> = listOf(),
    val totalPrice: Double = 0.0
)
