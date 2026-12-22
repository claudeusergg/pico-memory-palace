package palace

import kotlin.math.abs
import kotlin.math.sqrt
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PalaceLayoutTest {

    @Test
    fun returnsOnePositionPerCard() {
        val positions = PalaceLayout.place(count = 12, radiusMeters = 2.0)
        assertEquals(12, positions.size)
    }

    @Test
    fun everyPositionLiesOnTheRing() {
        val radius = 2.0
        PalaceLayout.place(count = 8, radiusMeters = radius).forEach { p ->
            val r = sqrt(p.x * p.x + p.z * p.z)
            assertTrue(abs(r - radius) < 1e-9, "radius was $r")
            assertEquals(1.6, p.y, 1e-9, "eye-level height")
        }
    }

    @Test
    fun positionsAreEvenlySpacedAroundTheCircle() {
        val positions = PalaceLayout.place(count = 4, radiusMeters = 1.0)
        // Four cards on a unit circle: each adjacent pair is sqrt(2) apart.
        for (i in positions.indices) {
            val a = positions[i]
            val b = positions[(i + 1) % positions.size]
            val d = sqrt((a.x - b.x) * (a.x - b.x) + (a.z - b.z) * (a.z - b.z))
            assertEquals(sqrt(2.0), d, 1e-9)
        }
    }

    @Test
    fun zeroCardsGivesEmptyLayout() {
        assertTrue(PalaceLayout.place(count = 0, radiusMeters = 2.0).isEmpty())
    }
}
