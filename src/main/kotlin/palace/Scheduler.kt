package palace

/** Applies SM-2 and tracks which cards are due on a given day (days since epoch). */
object Scheduler {

    fun schedule(card: Card, quality: Int, today: Int): Card {
        val reviewed = Sm2.review(card, quality)
        return reviewed.copy(dueDay = today + reviewed.intervalDays)
    }

    /** Cards due on or before [today], most overdue first. */
    fun dueCards(cards: List<Card>, today: Int): List<Card> =
        cards.filter { it.dueDay <= today }.sortedBy { it.dueDay }
}
