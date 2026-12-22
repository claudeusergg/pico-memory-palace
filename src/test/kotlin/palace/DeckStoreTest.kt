package palace

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class DeckStoreTest {

    @Test
    fun roundTripPreservesEveryField() {
        val cards = listOf(
            Card("a", "What is SM-2?", "A spaced-repetition algorithm", 2.36, 6, 2, 17),
            Card("b", "Line with | pipe", "and\nnewline? no: \\ backslash", 1.3, 0, 0, 0),
        )
        val restored = DeckStore.decode(DeckStore.encode(cards))
        assertEquals(cards, restored)
    }

    @Test
    fun decodeRejectsWrongFieldCount() {
        assertFailsWith<IllegalArgumentException> { DeckStore.decode("a|only|three") }
    }

    @Test
    fun emptyDeckRoundTrips() {
        assertEquals(emptyList(), DeckStore.decode(DeckStore.encode(emptyList())))
    }
}
