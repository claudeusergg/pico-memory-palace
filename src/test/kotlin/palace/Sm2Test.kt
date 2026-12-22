package palace

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class Sm2Test {

    @Test
    fun firstCorrectReviewSchedulesOneDay() {
        val card = Card(id = "a", front = "Q", back = "A")
        val next = Sm2.review(card, quality = 4)
        assertEquals(1, next.intervalDays)
        assertEquals(1, next.repetitions)
    }

    @Test
    fun secondCorrectReviewSchedulesSixDays() {
        val first = Sm2.review(Card("a", "Q", "A"), quality = 4)
        val second = Sm2.review(first, quality = 4)
        assertEquals(6, second.intervalDays)
        assertEquals(2, second.repetitions)
    }

    @Test
    fun laterReviewsGrowByEaseFactor() {
        var card = Card("a", "Q", "A")
        repeat(2) { card = Sm2.review(card, quality = 4) }
        val third = Sm2.review(card, quality = 4)
        assertEquals((6 * card.easeFactor).toInt(), third.intervalDays)
    }

    @Test
    fun failedReviewResetsRepetitionsAndInterval() {
        var card = Card("a", "Q", "A")
        repeat(3) { card = Sm2.review(card, quality = 5) }
        val failed = Sm2.review(card, quality = 2)
        assertEquals(0, failed.repetitions)
        assertEquals(1, failed.intervalDays)
    }

    @Test
    fun easeFactorNeverDropsBelowMinimum() {
        var card = Card("a", "Q", "A")
        repeat(20) { card = Sm2.review(card, quality = 0) }
        assertTrue(card.easeFactor >= Sm2.MIN_EASE, "ease was ${card.easeFactor}")
    }

    @Test
    fun qualityOutOfRangeIsRejected() {
        val card = Card("a", "Q", "A")
        val threw = runCatching { Sm2.review(card, quality = 6) }.isFailure
        assertTrue(threw, "quality 6 should be rejected")
    }
}
