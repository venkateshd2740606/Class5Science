package com.class5science.multiplayer

import com.class5science.domain.model.Class5ScienceGame
import com.class5science.domain.model.Difficulty
import com.class5science.domain.model.ScienceStepMode
import com.class5science.domain.model.MultiplayerMode
import com.class5science.domain.model.MultiplayerSession
import com.class5science.engine.Class5ScienceEngine
import com.class5science.engine.Class5ScienceGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: Class5ScienceGame? = null
    private var botGame: Class5ScienceGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = Class5ScienceGenerator.generate(seed, 1, difficulty)
        val game = Class5ScienceEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): Class5ScienceGame? = playerGame

    fun applyPlayerAction(game: Class5ScienceGame, action: (Class5ScienceGame) -> Class5ScienceGame): Class5ScienceGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): Class5ScienceGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            ScienceStepMode.STORY -> {
                if (Class5ScienceEngine.canNextStoryLine(game)) {
                    Class5ScienceEngine.nextStoryLine(game)
                } else {
                    Class5ScienceEngine.nextStep(game)
                }
            }
            ScienceStepMode.QUIZ -> {
                val answer = Class5ScienceEngine.botQuizAnswer(game) ?: return game
                val answered = Class5ScienceEngine.selectQuizAnswer(game, answer)
                if (answered.lastAnswerCorrect == true) Class5ScienceEngine.nextStep(answered) else answered
            }
            ScienceStepMode.STICKER -> Class5ScienceEngine.collectSticker(game)
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = Class5ScienceGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = Class5ScienceEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
