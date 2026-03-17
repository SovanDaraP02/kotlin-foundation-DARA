package day2

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: fix: resolve NPE in getFirstAdmin list access
//
// WHAT I FIXED:
//   - Line 14: return first.uppercase()
//   - firstOrNull() returns String? (nullable) — it returns null when no admin
//     is found in the list
//   - Calling .uppercase() directly on a nullable type causes a crash
//
// ERROR I GOT:
//   - Kotlin compile error: "Only safe (?.) or non-null asserted (!!.) calls
//     allowed on a nullable receiver of type String?"
//   - Would crash at runtime when list has no admin_ user
//
// HOW I SOLVED IT:
//   - Changed first.uppercase() → first?.uppercase() ?: "No admin found"
//   - ?. safely calls uppercase() only if first is not null
//   - ?: "No admin found" returns a friendly message when no admin exists
//     instead of crashing the program
// ──────────────────────────────────────────────────────────────────────────────

fun getFirstAdmin(users: List<String?>): String {
    val first = users.firstOrNull { it?.startsWith("admin_") == true }
    return first?.uppercase() ?: "No admin found"
}

fun main() {
    val users = listOf("alice", null, "admin_bob", "charlie")
    println(getFirstAdmin(users))

    val noAdmins = listOf("alice", "bob")
    println(getFirstAdmin(noAdmins))
}