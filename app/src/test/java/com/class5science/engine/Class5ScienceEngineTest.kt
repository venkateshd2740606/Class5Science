package com.class5science.engine

import com.class5science.domain.model.Difficulty
import com.class5science.domain.model.GameStatus
import com.class5science.domain.model.ScienceStepMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Class5ScienceEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(Class5ScienceEngine.validateLevel(level))
    }

    @Test
    fun nextStoryLine_advancesThroughStory() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class5ScienceEngine.createInitialGame(level)
        assertEquals(0, game.currentStoryLineIndex)
        game = Class5ScienceEngine.nextStoryLine(game)
        assertEquals(1, game.currentStoryLineIndex)
    }

    @Test
    fun nextStep_advancesFromStoryToQuiz() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class5ScienceEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) {
            game = Class5ScienceEngine.nextStoryLine(game)
        }
        game = Class5ScienceEngine.nextStep(game)
        assertEquals(ScienceStepMode.QUIZ, game.currentStep)
    }

    @Test
    fun selectQuizAnswer_correctAdvancesToSticker() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class5ScienceEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class5ScienceEngine.nextStoryLine(game) }
        game = Class5ScienceEngine.nextStep(game)
        game = Class5ScienceEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        assertTrue(game.lastAnswerCorrect == true)
        game = Class5ScienceEngine.nextStep(game)
        assertEquals(ScienceStepMode.STICKER, game.currentStep)
    }

    @Test
    fun collectSticker_completesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class5ScienceEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class5ScienceEngine.nextStoryLine(game) }
        game = Class5ScienceEngine.nextStep(game)
        game = Class5ScienceEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        game = Class5ScienceEngine.nextStep(game)
        game = Class5ScienceEngine.collectSticker(game)
        assertTrue(game.isCompleted)
        assertTrue(game.stickersEarned.contains(level.lesson.stickerReward))
    }

    @Test
    fun scienceLessonBank_hasAtLeast12Lessons() {
        assertTrue(ScienceLessonBank.all.size >= 12)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = Class5ScienceGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(Class5ScienceEngine.validateLevel(level))
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = Class5ScienceEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = Class5ScienceEngine.nextStoryLine(game) }
        game = Class5ScienceEngine.nextStep(game)
        assertTrue(Class5ScienceEngine.canApplyHint(game))
        val hinted = Class5ScienceEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.lesson.quizCorrectIndex))
    }
}
