package com.artspace

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Artwork(
    @StringRes val titleRes: Int,
    @StringRes val authorRes: Int,
    @DrawableRes val imageRes: Int
)