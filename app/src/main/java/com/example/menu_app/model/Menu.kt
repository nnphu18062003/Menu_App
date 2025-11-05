package com.example.menu_app.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
data class Menu(
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int,
    @StringRes val priceResourceId: Int,
    @StringRes val descriptionResourceId: Int
)
