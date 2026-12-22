package palace

/**
 * Line-based text format: one card per line, fields separated by `|`.
 * Field values are escaped so `|`, newline and `\` survive a round trip.
 */
object DeckStore {
    private const val FIELDS = 7

    fun encode(cards: List<Card>): String =
        cards.joinToString("\n") { c ->
            listOf(c.id, c.front, c.back, c.easeFactor.toString(), c.intervalDays.toString(),
                c.repetitions.toString(), c.dueDay.toString())
                .joinToString("|") { escape(it) }
        }

    fun decode(text: String): List<Card> =
        text.lines().filter { it.isNotEmpty() }.map { line ->
            val parts = splitEscaped(line)
            require(parts.size == FIELDS) { "expected $FIELDS fields, got ${parts.size}" }
            Card(
                id = parts[0],
                front = parts[1],
                back = parts[2],
                easeFactor = parts[3].toDouble(),
                intervalDays = parts[4].toInt(),
                repetitions = parts[5].toInt(),
                dueDay = parts[6].toInt(),
            )
        }

    private fun escape(s: String): String =
        s.replace("\\", "\\\\").replace("|", "\\|").replace("\n", "\\n")

    private fun splitEscaped(line: String): List<String> {
        val out = mutableListOf<String>()
        val cur = StringBuilder()
        var i = 0
        while (i < line.length) {
            val ch = line[i]
            when {
                ch == '\\' && i + 1 < line.length -> {
                    cur.append(when (line[i + 1]) { 'n' -> '\n'; else -> line[i + 1] })
                    i += 2
                    continue
                }
                ch == '|' -> { out += cur.toString(); cur.clear() }
                else -> cur.append(ch)
            }
            i++
        }
        out += cur.toString()
        return out
    }
}
