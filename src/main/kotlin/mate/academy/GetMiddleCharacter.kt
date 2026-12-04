package mate.academy

// implement the `getMiddleString()` function, which takes a string
// and returns middle character (or characters) as a string

fun getMiddleString(originalString: String): String {
    if (originalString.isEmpty()) return ""
    val len = originalString.length
    return originalString.substring((len - 1) / 2, len / 2 + 1)
}
