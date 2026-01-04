package com.example.malawi_culture.data.model


import androidx.compose.ui.graphics.painter.Painter
import androidx.annotation.DrawableRes
import com.example.malawi_culture.R


data class Tribe(
    val id: Int,
    val name: String,
    val description: String,
    val region: String,
    val population: String,
    val traditionalFoods: List<String>,
    val dances: List<String>,
    val culturalPractices: List<String>,
    val headerImage: Int = R.drawable.placeholder,

    @DrawableRes val foodImages: List<Int> = emptyList(),
    @DrawableRes val danceImages: List<Int> = emptyList(),
    @DrawableRes val practiceImages: List<Int> = emptyList(),
    @DrawableRes val attireImages: List<Int> = emptyList(),
    @DrawableRes val craftImages: List<Int> = emptyList()
)

data class CultureItem(
    val id: Int,
    val title: String,
    val description: String,
    val type: CultureType,
    val tribeId: Int,
    val imageResList: List<Int> = emptyList()    // multiple images for slideshow
)

enum class CultureType {
    FOOD, DANCE, CEREMONY, ATTIRE, CRAFT
}