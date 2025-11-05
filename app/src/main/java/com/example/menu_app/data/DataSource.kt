package com.example.menu_app.data

import com.example.menu_app.model.Menu
import com.example.menu_app.R

class DataSource {
    fun loadMenu(): List<Menu>{
        return listOf<Menu>(
            Menu(R.string.menu1, R.drawable.img_7675, R.string.price1, R.string.description1),
            Menu(R.string.menu2, R.drawable.img_7676, R.string.price2, R.string.description2),
            Menu(R.string.menu3, R.drawable.img_7677, R.string.price3, R.string.description3),
            Menu(R.string.menu4, R.drawable.img_7680, R.string.price4, R.string.description4),
            Menu(R.string.menu5, R.drawable.img_7681, R.string.price5, R.string.description5),
            Menu(R.string.menu6, R.drawable.img_7684, R.string.price6, R.string.description6),
            Menu(R.string.menu7, R.drawable.img_7685, R.string.price7, R.string.description7),
            Menu(R.string.menu8, R.drawable.img_7686, R.string.price8, R.string.description8),
            Menu(R.string.menu9, R.drawable.img_7687, R.string.price9, R.string.description9),
            Menu(R.string.menu10, R.drawable.img_7688, R.string.price10, R.string.description10),
            Menu(R.string.menu11, R.drawable.img_7689, R.string.price11, R.string.description11)
        )
    }
}