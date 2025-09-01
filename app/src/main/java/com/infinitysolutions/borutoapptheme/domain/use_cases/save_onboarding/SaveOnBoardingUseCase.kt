package com.infinitysolutions.borutoapptheme.domain.use_cases.save_onboarding

import androidx.compose.ui.graphics.painter.BrushPainter
import com.infinitysolutions.borutoapptheme.data.repository.Repository

class SaveOnBoardingUseCase(
    private val repository : Repository
) {
    suspend operator fun invoke(completed:Boolean){
        repository.saveOnBoardingState(completed = completed)
    }
}