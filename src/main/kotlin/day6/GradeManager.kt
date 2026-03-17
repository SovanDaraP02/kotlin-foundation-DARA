package day6

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: feat: implement grade manager menu and data model
// COMMIT: feat: implement add student and add grade features
// COMMIT: feat: implement view students and statistics
// COMMIT: feat: add coroutine saveData with runBlocking
//
// WHAT WAS MISSING — ALL FUNCTIONS HAD TODO STUBS:
//
//   1. saveData() — had TODO("Print saving, delay, print saved")
//      FIXED: Prints "💾 Saving...", calls delay(500) (coroutine suspend),
//             then prints "✅ Saved!"
//             This is a suspend function — must be called inside runBlocking{}
//
//   2. addStudent() — had TODO stub
//      FIXED: Reads name from readLine()
//             Validates name is not null or empty
//             Creates Student with auto-incremented nextId
//             Adds to students list
//             Calls runBlocking { saveData() } to simulate saving
//
//   3. addGrade() — had TODO stub
//      FIXED: Shows list of current students first
//             Reads studentId and validates student exists
//             Reads subject name (validates not empty)
//             Reads score and validates it is between 0.0 and 100.0
//             Creates Grade and adds to grades list
//             Calls runBlocking { saveData() }
//
//   4. viewAllStudents() — had TODO stub
//      FIXED: Handles empty list with friendly message
//             For each student, filters grades by studentId
//             Calculates average score using .average() (no for-loop)
//             Prints student ID, name, and average score
//
//   5. viewStudentGrades() — had TODO stub
//      FIXED: Reads student ID and finds matching student
//             Filters grades list by studentId
//             For each grade, calls evaluate() to get GradeResult
//             Prints subject, score, and result label (Distinction/Pass/Fail)
//
//   6. showStatistics() — had TODO stub
//      FIXED: Uses collection operators only — no for-loops:
//             - allScores via .map { it.score }
//             - classAvg via .average()
//             - topStudent via .groupBy().mapValues().maxByOrNull()
//             - result counts via .groupBy { it::class.simpleName }.mapValues { size }
//             Prints total students, class average, top student, D/P/F counts
//
//   7. Added label() extension function on GradeResult
//      FIXED: Maps each GradeResult subclass to a readable emoji string
//             Used in viewStudentGrades() to print result clearly
//
// ISSUES SOLVED:
//   - All TODO stubs threw NotImplementedError → complete working CLI app
//   - Input validation added everywhere — invalid input never crashes the app
//   - Coroutine requirement met: saveData() uses delay(), called with runBlocking
//   - Collection operators used for all stats — no manual for-loops
// ──────────────────────────────────────────────────────────────────────────────

// ── DATA MODEL ────────────────────────────────────────────────────────────────

data class Student(val id: Int, val name: String)

data class Grade(val studentId: Int, val subject: String, val score: Double)

sealed class GradeResult {
    data class Distinction(val score: Double) : GradeResult()
    data class Pass(val score: Double)        : GradeResult()
    data class Fail(val score: Double)        : GradeResult()
}

fun evaluate(score: Double): GradeResult = when {
    score >= 85 -> GradeResult.Distinction(score)
    score >= 60 -> GradeResult.Pass(score)
    else        -> GradeResult.Fail(score)
}

fun GradeResult.label(): String = when (this) {
    is GradeResult.Distinction -> "🏆 Distinction"
    is GradeResult.Pass        -> "✅ Pass"
    is GradeResult.Fail        -> "❌ Fail"
}

// ── IN-MEMORY STORAGE ─────────────────────────────────────────────────────────

val students = mutableListOf<Student>()
val grades   = mutableListOf<Grade>()
var nextId   = 1

// ── COROUTINE ─────────────────────────────────────────────────────────────────

suspend fun saveData() {
    println("💾 Saving...")
    delay(500)
    println("✅ Saved!")
}

// ── FEATURES ──────────────────────────────────────────────────────────────────

fun addStudent() {
    print("Enter student name: ")
    val name = readLine()?.trim()
    if (name.isNullOrEmpty()) {
        println("❌ Name cannot be empty.")
        return
    }
    val student = Student(id = nextId++, name = name)
    students.add(student)
    runBlocking { saveData() }
    println("✅ Added student: ${student.name} (ID: ${student.id})")
}

fun addGrade() {
    if (students.isEmpty()) {
        println("⚠️ No students yet. Add a student first.")
        return
    }

    println("Students:")
    students.forEach { println("  [${it.id}] ${it.name}") }

    print("Enter student ID: ")
    val studentId = readLine()?.trim()?.toIntOrNull()
    if (studentId == null || students.none { it.id == studentId }) {
        println("❌ Student not found.")
        return
    }

    print("Enter subject: ")
    val subject = readLine()?.trim()
    if (subject.isNullOrEmpty()) {
        println("❌ Subject cannot be empty.")
        return
    }

    print("Enter score (0–100): ")
    val score = readLine()?.trim()?.toDoubleOrNull()
    if (score == null || score !in 0.0..100.0) {
        println("❌ Score must be between 0 and 100.")
        return
    }

    grades.add(Grade(studentId = studentId, subject = subject, score = score))
    runBlocking { saveData() }
    println("✅ Grade added.")
}

fun viewAllStudents() {
    if (students.isEmpty()) {
        println("📭 No students found.")
        return
    }
    println("All Students:")
    students.forEach { student ->
        val studentGrades = grades.filter { it.studentId == student.id }
        val avg = if (studentGrades.isEmpty()) "N/A"
        else "%.1f".format(studentGrades.map { it.score }.average())
        println("  [${student.id}] ${student.name} | Avg Score: $avg")
    }
}

fun viewStudentGrades() {
    print("Enter student ID: ")
    val studentId = readLine()?.trim()?.toIntOrNull()
    val student = students.find { it.id == studentId }

    if (student == null) {
        println("❌ Student not found.")
        return
    }

    val studentGrades = grades.filter { it.studentId == studentId }
    if (studentGrades.isEmpty()) {
        println("📭 No grades for ${student.name}.")
        return
    }

    println("Grades for ${student.name}:")
    studentGrades.forEach { g ->
        val result = evaluate(g.score).label()
        println("  ${g.subject}: ${g.score} — $result")
    }
}

fun showStatistics() {
    if (students.isEmpty()) {
        println("📭 No data available.")
        return
    }

    val allScores = grades.map { it.score }
    val classAvg = if (allScores.isEmpty()) 0.0 else allScores.average()

    val topStudent = grades
        .groupBy { it.studentId }
        .mapValues { (_, g) -> g.map { it.score }.average() }
        .maxByOrNull { it.value }
        ?.let { (id, avg) -> students.find { it.id == id }?.name to avg }

    val resultCounts = grades
        .map { evaluate(it.score) }
        .groupBy { it::class.simpleName }
        .mapValues { it.value.size }

    println("📊 Class Statistics:")
    println("  Total students   : ${students.size}")
    println("  Class average    : ${"%.1f".format(classAvg)}")
    println("  Top student      : ${topStudent?.first ?: "N/A"} (${"%.1f".format(topStudent?.second ?: 0.0)})")
    println("  Distinctions     : ${resultCounts["Distinction"] ?: 0}")
    println("  Passes           : ${resultCounts["Pass"] ?: 0}")
    println("  Fails            : ${resultCounts["Fail"] ?: 0}")
}

// ── MENU ─────────────────────────────────────────────────────────────────────

fun showMenu() {
    println("""
        ╔══════════════════════════╗
        ║    📚 Grade Manager      ║
        ╠══════════════════════════╣
        ║ [1] Add student          ║
        ║ [2] Add grade            ║
        ║ [3] View all students    ║
        ║ [4] View student grades  ║
        ║ [5] Show statistics      ║
        ║ [0] Quit                 ║
        ╚══════════════════════════╝
    """.trimIndent())
    print("Choose: ")
}

fun main() {
    println("🎓 Welcome to Grade Manager!")
    var running = true
    while (running) {
        showMenu()
        when (readLine()?.trim()) {
            "1"  -> addStudent()
            "2"  -> addGrade()
            "3"  -> viewAllStudents()
            "4"  -> viewStudentGrades()
            "5"  -> showStatistics()
            "0"  -> { println("👋 Goodbye!"); running = false }
            else -> println("❌ Invalid option. Please try again.")
        }
        println()
    }
}