package day5

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: feat: implement collection operations on student list
//
// WHAT WAS MISSING — ALL 6 FUNCTIONS HAD TODO STUBS:
//
//   1. getAllNames() — had TODO("Use map to extract names")
//      FIXED: students.map { it.name }
//             map transforms each Student into just their name String
//
//   2. getPassingStudents() — had TODO("Use filter + sortedByDescending")
//      FIXED: students.filter { it.score >= 60 }.sortedByDescending { it.score }
//             filter keeps only passing students
//             sortedByDescending orders highest score first
//
//   3. groupByMajor() — had TODO("Use groupBy")
//      FIXED: students.groupBy { it.major }
//             groupBy creates a Map where key = major, value = list of students
//
//   4. averageScorePerMajor() — had TODO("Use groupBy + mapValues + map + average")
//      FIXED: students.groupBy { it.major }
//                     .mapValues { (_, list) -> list.map { it.score }.average() }
//             First groups by major, then transforms each group's list
//             into just scores, then calculates average
//
//   5. getTopStudents(n) — had TODO("Use sortedByDescending + take")
//      FIXED: students.sortedByDescending { it.score }.take(n)
//             Sorts all students by score descending, then takes first N
//
//   6. printSummaryReport() — had TODO("Use 'with' scope function")
//      FIXED: Used with(students) { ... } as required
//             Inside with block: count total, count passing, find top student
//             maxByOrNull used to find highest scorer safely (returns null if empty)
//
// ISSUES SOLVED:
//   - All 6 functions threw NotImplementedError → all now return correct results
//   - No for-loops used anywhere — all processing uses functional operators
//   - Scope function 'with' used in printSummaryReport as required
// ──────────────────────────────────────────────────────────────────────────────

data class Student(
    val id: Int,
    val name: String,
    val score: Double,
    val major: String
)

val students = listOf(
    Student(1,  "Alice",   92.5, "Engineering"),
    Student(2,  "Bob",     45.0, "Design"),
    Student(3,  "Charlie", 78.0, "Engineering"),
    Student(4,  "Diana",   88.5, "Business"),
    Student(5,  "Edward",  55.0, "Design"),
    Student(6,  "Fiona",   95.0, "Engineering"),
    Student(7,  "George",  30.0, "Business"),
    Student(8,  "Hannah",  72.0, "Design"),
    Student(9,  "Ivan",    61.5, "Business"),
    Student(10, "Julia",   83.0, "Engineering"),
)

fun getAllNames(): List<String> =
    students.map { it.name }

fun getPassingStudents(): List<Student> =
    students.filter { it.score >= 60 }.sortedByDescending { it.score }

fun groupByMajor(): Map<String, List<Student>> =
    students.groupBy { it.major }

fun averageScorePerMajor(): Map<String, Double> =
    students.groupBy { it.major }.mapValues { (_, list) -> list.map { it.score }.average() }

fun getTopStudents(n: Int = 3): List<Student> =
    students.sortedByDescending { it.score }.take(n)

fun printSummaryReport() {
    with(students) {
        val total = size
        val passingCount = count { it.score >= 60 }
        val topStudent = maxByOrNull { it.score }?.name ?: "N/A"
        println("Total students: $total")
        println("Passing students: $passingCount")
        println("Top student: $topStudent")
    }
}

fun main() {
    println("=== All Names ===")
    println(getAllNames())

    println("\n=== Passing Students (sorted by score) ===")
    getPassingStudents().forEach { println("  ${it.name}: ${it.score}") }

    println("\n=== Grouped by Major ===")
    groupByMajor().forEach { (major, list) ->
        println("  $major: ${list.map { it.name }}")
    }

    println("\n=== Average Score per Major ===")
    averageScorePerMajor().forEach { (major, avg) ->
        println("  $major: ${"%.1f".format(avg)}")
    }

    println("\n=== Top 3 Students ===")
    getTopStudents().forEach { println("  ${it.name}: ${it.score}") }

    println("\n=== Summary Report ===")
    printSummaryReport()
}