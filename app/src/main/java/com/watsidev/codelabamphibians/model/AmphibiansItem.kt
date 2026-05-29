package com.watsidev.codelabamphibians.model

import com.google.gson.annotations.SerializedName


data class AmphibiansItem(
    val description: String,
    @SerializedName("img_src")
    val imgSrc: String,
    val name: String,
    val type: String
)