package com.fuuastisb.unistaffmanager.ui.dashboard

import androidx.annotation.DrawableRes
data class DashboardItem(
    val title: String,
    @DrawableRes val icon: Int,
    val route: String
)

