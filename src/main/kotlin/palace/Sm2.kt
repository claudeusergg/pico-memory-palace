package palace

import kotlin.math.roundToInt

/** A flashcard and its spaced-repetition state. */
data class Card(
    val id: String,
    val front: String,
    val back: String,
    val easeFactor: Double = 2.5,
    val intervalDays: Int = 0,
    val repetitions: Int = 0,
    val dueDay: Int = 0,
)

/**
 * SM-2 spaced-repetition scheduler (Wozniak, 1987).
 * Quality is the recall grade from 0 (blackout) to 5 (perfect).
 */
object Sm2 {
    const val MIN_EASE = 1.3
    private const val MAX_QUALITY = 5

    fun review(card: Card, quality: Int): Card {
        require(quality in 0..MAX_QUALITY) { "quality must be 0..5, was $quality" }

        val penalty = MAX_QUALITY - quality
        val ease = (card.easeFactor + (0.1 - penalty * (0.08 + penalty * 0.02)))
            .coerceAtLeast(MIN_EASE)

        if (quality < 3) {
            return card.copy(easeFactor = ease, repetitions = 0, intervalDays = 1)
        }

        val interval = when (card.repetitions) {
            0 -> 1
            1 -> 6
            else -> (card.intervalDays * ease).roundToInt()
        }
        return card.copy(
            easeFactor = ease,
            repetitions = card.repetitions + 1,
            intervalDays = interval,
        )
    }
}
