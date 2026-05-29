package com.watsidev.codelabamphibians.ui.screens

import com.watsidev.codelabamphibians.model.AmphibiansItem

data class AmphibiansUiState(
    val amphibiansList: List<AmphibiansItem> = emptyList()
)
