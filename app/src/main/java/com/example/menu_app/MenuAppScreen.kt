package com.example.menu_app

import androidx.annotation.StringRes

enum class MenuAppScreen(@StringRes val title: Int) {
    Start(title = R.string.app_name),
    Summary(title = R.string.order_summary)
}
