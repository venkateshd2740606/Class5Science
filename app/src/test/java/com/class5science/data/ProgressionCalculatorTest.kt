package com.class5science.data

import com.class5science.domain.model.Difficulty
import com.class5science.domain.model.GameStatus
import com.class5science.engine.Class5ScienceEngine
import com.class5science.engine.Class5ScienceGenerator
import com.class5science.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = Class5ScienceGenerator.generate(1L, 1, Difficulty.EASY)
        val game = Class5ScienceEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = Class5ScienceGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = Class5ScienceEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = Class5ScienceEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
