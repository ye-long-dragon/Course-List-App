package com.example.baraclan.courselist.models

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes


data class Topic(
    @StringRes val stringResourceId: Int,
    val intCardId: Int,
    @DrawableRes val imageResourceId: Int
)
