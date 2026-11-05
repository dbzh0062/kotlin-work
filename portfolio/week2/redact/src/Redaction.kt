// COMP2850 Portfolio: Week 2
// Function to redact sensitive information in a string
fun redact(document: String, text: String, ch: Char = 'X'): String {
    val replacement = buildString {
        repeat(text.length) {
            append(ch)
        }
    }
    return document.replace(text, replacement)
}