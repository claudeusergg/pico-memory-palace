package palace

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** A point in metres, in a right-handed frame where -z is straight ahead. */
data class Position(val x: Double, val y: Double, val z: Double)

/** Places memory cards evenly on a ring around the viewer at eye level. */
object PalaceLayout {
    const val EYE_HEIGHT_METERS = 1.6

    fun place(count: Int, radiusMeters: Double): List<Position> {
        require(count >= 0) { "count must be non-negative, was $count" }
        require(radiusMeters > 0) { "radius must be positive, was $radiusMeters" }

        return List(count) { i ->
            val angle = 2 * PI * i / count
            Position(
                x = radiusMeters * sin(angle),
                y = EYE_HEIGHT_METERS,
                z = -radiusMeters * cos(angle),
            )
        }
    }
}
