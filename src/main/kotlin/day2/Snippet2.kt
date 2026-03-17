package day2

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: fix: resolve NPE in getServerPort env variable
//
// WHAT I FIXED:
//   - Line 15: return portStr.toInt()
//   - portStr is String? (nullable) — System.getenv("PORT") returns null
//     when the PORT environment variable is not set on the machine
//
// ERROR I GOT:
//   - Kotlin compile error: "Only safe (?.) or non-null asserted (!!.) calls allowed
//     on a nullable receiver of type String?"
//   - Would also crash at runtime with NullPointerException if somehow passed
//
// HOW I SOLVED IT:
//   - Changed portStr.toInt() → portStr?.toIntOrNull() ?: 8080
//   - toIntOrNull() is safer than toInt() — returns null instead of throwing
//     an exception if the string is not a valid number
//   - ?: 8080 provides a default port when PORT is not set
// ──────────────────────────────────────────────────────────────────────────────

fun getServerPort(): Int {
    val portStr: String? = System.getenv("PORT")
    return portStr?.toIntOrNull() ?: 8080
}

fun main() {
    println("Server running on port: ${getServerPort()}")
}