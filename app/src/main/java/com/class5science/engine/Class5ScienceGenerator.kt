package com.class5science.engine

import com.class5science.domain.model.Difficulty
import com.class5science.domain.model.GenerationProfile
import com.class5science.domain.model.Class5ScienceLevel

object Class5ScienceGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): Class5ScienceLevel {
        val lessonIndex = resolveLessonIndex(levelNumber, generationProfile)
        return buildLevel(seed, levelNumber, difficulty, lessonIndex, isEndless = difficulty == Difficulty.ENDLESS)
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): Class5ScienceLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Kids Science Level\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun buildLevel(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        lessonIndex: Int,
        isTutorial: Boolean = false,
        isEndless: Boolean = false,
        isReview: Boolean = false
    ): Class5ScienceLevel {
        val lesson = ScienceLessonBank.byIndex(lessonIndex)
        return Class5ScienceLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            lesson = lesson,
            isTutorial = isTutorial,
            isEndless = isEndless,
            isReview = isReview
        )
    }

    private fun resolveLessonIndex(levelNumber: Int, profile: GenerationProfile): Int {
        val base = (levelNumber - 1).coerceAtLeast(0) % ScienceLessonBank.all.size
        return (base + profile.lessonOffsetModifier).coerceIn(0, ScienceLessonBank.all.lastIndex)
    }
}
