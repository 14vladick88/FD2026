package seminar4

fun parseSeats(raw: Any?): Int? {
    val number = when (raw) {
        is Int -> raw
        is String -> raw.trim().toIntOrNull()
        else -> null
    } ?: return null

    return if (number > 0) number else null
}
