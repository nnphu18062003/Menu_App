package com.example.menu_app.data

import android.content.Context
import com.example.menu_app.R

object DataSource {
    private val menuResources = listOf(
        Triple(R.string.menu1, R.drawable.img_7675, R.string.price1) to R.string.description1,
        Triple(R.string.menu2, R.drawable.img_7676, R.string.price2) to R.string.description2,
        Triple(R.string.menu3, R.drawable.img_7677, R.string.price3) to R.string.description3,
        Triple(R.string.menu4, R.drawable.img_7680, R.string.price4) to R.string.description4,
        Triple(R.string.menu5, R.drawable.img_7681, R.string.price5) to R.string.description5,
        Triple(R.string.menu6, R.drawable.img_7684, R.string.price6) to R.string.description6,
        Triple(R.string.menu7, R.drawable.img_7685, R.string.price7) to R.string.description7,
        Triple(R.string.menu8, R.drawable.img_7686, R.string.price8) to R.string.description8,
        Triple(R.string.menu9, R.drawable.img_7687, R.string.price9) to R.string.description9,
        Triple(R.string.menu10, R.drawable.img_7688, R.string.price10) to R.string.description10,
        Triple(R.string.menu11, R.drawable.img_7689, R.string.price11) to R.string.description11
    )

    fun loadOrderItems(context: Context): List<OrderItem> {
        return menuResources.map { (triple, descriptionRes) ->
            val (nameRes, imageRes, priceRes) = triple
            val name = context.getString(nameRes)
            val priceString = context.getString(priceRes)
            val price = priceString.replace(Regex("[^\\d]"), "").toDoubleOrNull() ?: 0.0

            OrderItem(
                name = name,
                price = price,
                imageRes = imageRes,
                descriptionRes = descriptionRes
            )
        }
    }
}
