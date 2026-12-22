package palace

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlin.test.assertFalse

class SchedulerTest {

    @Test
    fun scheduleSetsDueDayFromIntervalAfterToday() {
        val card = Scheduler.schedule(Card("a", "Q", "A"), quality = 4, today = 100)
        assertEquals(101, card.dueDay)
    }

    @Test
    fun dueCardsReturnsOnlyCardsDueOnOrBeforeToday() {
        val cards = listOf(
            Card("early", "Q", "A", dueDay = 5),
            Card("today", "Q", "A", dueDay = 10),
            Card("later", "Q", "A", dueDay = 11),
        )
        val due = Scheduler.dueCards(cards, today = 10).map { it.id }
        assertEquals(listOf("early", "today"), due)
    }

    @Test
    fun dueCardsAreOrderedMostOverdueFirst() {
        val cards = listOf(
            Card("b", "Q", "A", dueDay = 9),
            Card("a", "Q", "A", dueDay = 2),
        )
        assertEquals(listOf("a", "b"), Scheduler.dueCards(cards, today = 10).map { it.id })
    }

    @Test
    fun newCardsWithDueDayZeroAreDueImmediately() {
        assertTrue(Scheduler.dueCards(listOf(Card("n", "Q", "A")), today = 0).isNotEmpty())
    }

    @Test
    fun cardNotYetDueIsExcluded() {
        assertFalse(Scheduler.dueCards(listOf(Card("x", "Q", "A", dueDay = 50)), today = 49).any())
    }
}
