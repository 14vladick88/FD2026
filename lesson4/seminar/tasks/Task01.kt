package seminar4

fun displayName(name: String?): String {
    return name?.trim()?.takeIf { it.isNotEmpty() } ?: "Гость"
}
