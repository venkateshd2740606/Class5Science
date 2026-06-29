package com.class5science.engine

import com.class5science.domain.model.Difficulty

object TutorialLevels {

    val all = (0 until 3).map { index ->
        Class5ScienceGenerator.buildLevel(
            seed = index + 1L,
            levelNumber = index + 1,
            difficulty = Difficulty.BEGINNER,
            lessonIndex = index,
            isTutorial = true
        )
    }

    fun getTutorialLevel(index: Int) = all.getOrNull(index)
}
