package com.sifu.mycomponentjetpack

import androidx.annotation.DrawableRes

data class CarouselItem(
    @DrawableRes val imageResId: Int,
    val contentDescription: String
)
val items = listOf(
    CarouselItem(R.drawable.buy, "cupcake"),
    CarouselItem(R.drawable.buy, "donut"),
    CarouselItem(R.drawable.buy, "donut")
)