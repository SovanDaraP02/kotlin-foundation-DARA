package day2

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: fix: resolve NPE in findUserById null return
//
// WHAT I FIXED:
//   - Line 18: println(userName.uppercase())
//   - userName is String? (nullable) — calling .uppercase() directly causes crash
//
// ERROR I GOT:
//   - NullPointerException at runtime when findUserById(99) returns null
//   - Kotlin compile warning: "Only safe (?.) or non-null asserted (!!.) calls allowed"
//
// HOW I SOLVED IT:
//   - Changed userName.uppercase() → userName?.uppercase() ?: "User not found"
//   - ?. means: only call uppercase() IF userName is not null
//   - ?: means: if it IS null, print "User not found" instead of crashing
// ──────────────────────────────────────────────────────────────────────────────

fun findUserById(id: Int): String? {
    val db = mapOf(1 to "Alice", 2 to "Bob")
    return db[id]
}

fun main() {
    val userName = findUserById(99)
    println(userName?.uppercase() ?: "User not found")
}