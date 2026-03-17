package day4

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: feat: complete Student Course Grade domain models
// COMMIT: feat: add sealed class GradeResult
// COMMIT: feat: add companion object factory to Student
// COMMIT: feat: add food app domain models
//
// WHAT WAS MISSING / TODO STUBS I FIXED:
//
//   1. Student.describe() — had TODO("Return a readable description")
//      FIXED: Returns "Student #$id | $name | $emailStr | Major: $major"
//             Used ?: to handle nullable email safely
//
//   2. Course.describe() — had TODO("Return a readable description")
//      FIXED: Returns "Course [$code] $title | Max: $maxStudents | Credits: $creditHours"
//
//   3. Grade.describe() — had TODO("Return: '<name> scored <score> in <course> — PASS/FAIL'")
//      FIXED: Added isPassing computed property (score >= 60.0)
//             Returns full readable string with PASS/FAIL label
//
//   4. Sealed class GradeResult — was commented out with TODO
//      FIXED: Implemented with 3 subclasses:
//             - Distinction (score >= 85)
//             - Pass        (score >= 60)
//             - Fail        (score < 60)
//             Each holds the score as a property
//
//   5. evaluate(score) function — was missing entirely
//      FIXED: Uses when expression to map Double → GradeResult
//
//   6. Companion object in Student — was TODO comment only
//      FIXED: Added private counter that increments on each Student creation
//             Added Student.create(name, email, major) factory function
//             that auto-assigns IDs so callers don't manage IDs manually
//
//   7. Section D: Own app domain — was TODO comment only
//      FIXED: Added food app models using OOP concepts:
//             - interface Priceable with formattedPrice()
//             - FoodItem implements both Describable and Priceable
//             - sealed class OrderStatus (Pending, Preparing, Delivered, Cancelled)
//             - FoodOrder with computed total and describe() using when
//
// ISSUES SOLVED:
//   - All TODO stubs threw NotImplementedError at runtime
//   - describe() functions returned nothing → now return readable strings
//   - No sealed class or companion object → both fully implemented
// ──────────────────────────────────────────────────────────────────────────────

// ── SECTION A: Core domain models ────────────────────────────────────────────

interface Describable {
    fun describe(): String
}

data class Student(
    val id: Int,
    val name: String,
    val email: String?,
    val major: String = "Undeclared"
) : Describable {
    override fun describe(): String {
        val emailStr = email ?: "No email"
        return "Student #$id | $name | $emailStr | Major: $major"
    }

    companion object {
        private var counter = 0

        fun create(name: String, email: String? = null, major: String = "Undeclared"): Student {
            counter++
            return Student(id = counter, name = name, email = email, major = major)
        }

        fun getCount(): Int = counter
    }
}

data class Course(
    val code: String,
    val title: String,
    val maxStudents: Int = 30,
    val creditHours: Int = 3
) : Describable {
    override fun describe(): String =
        "Course [$code] $title | Max: $maxStudents students | Credits: $creditHours"
}

data class Grade(
    val student: Student,
    val course: Course,
    val score: Double
) : Describable {
    val isPassing: Boolean get() = score >= 60.0

    override fun describe(): String {
        val result = if (isPassing) "PASS" else "FAIL"
        return "${student.name} scored $score in ${course.title} — $result"
    }
}

// ── SECTION B: Sealed class ───────────────────────────────────────────────────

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

// ── SECTION D: Food app domain ────────────────────────────────────────────────

interface Priceable {
    val price: Double
    fun formattedPrice(): String = "$${"%.2f".format(price)}"
}

data class FoodItem(
    val id: Int,
    val name: String,
    override val price: Double,
    val isVegetarian: Boolean = false
) : Describable, Priceable {
    override fun describe(): String {
        val vegLabel = if (isVegetarian) "🌱 Veg" else "🍖 Non-veg"
        return "$name | ${formattedPrice()} | $vegLabel"
    }
}

sealed class OrderStatus {
    object Pending    : OrderStatus()
    object Preparing  : OrderStatus()
    object Delivered  : OrderStatus()
    data class Cancelled(val reason: String) : OrderStatus()
}

data class FoodOrder(
    val id: Int,
    val items: List<FoodItem>,
    var status: OrderStatus = OrderStatus.Pending
) : Describable {
    val total: Double get() = items.sumOf { it.price }
    override fun describe(): String {
        val statusLabel = when (status) {
            is OrderStatus.Pending   -> "⏳ Pending"
            is OrderStatus.Preparing -> "👨‍🍳 Preparing"
            is OrderStatus.Delivered -> "✅ Delivered"
            is OrderStatus.Cancelled -> "❌ Cancelled: ${(status as OrderStatus.Cancelled).reason}"
        }
        return "Order #$id | Total: ${"%.2f".format(total)} | $statusLabel"
    }
}

// ── MAIN ─────────────────────────────────────────────────────────────────────

fun main() {
    // Test Student with companion object
    val s1 = Student.create("Alice", "alice@school.com", "Engineering")
    val s2 = Student.create("Bob", major = "Design")
    println(s1.describe())
    println(s2.describe())
    println("Total students created: ${Student.getCount()}")

    // Test Course and Grade
    val course = Course("CS101", "Intro to Kotlin", maxStudents = 25)
    println(course.describe())

    val grade = Grade(s1, course, 92.5)
    println(grade.describe())

    // Test sealed class with when
    val scores = listOf(95.0, 72.0, 45.0)
    scores.forEach { score ->
        val result = when (val r = evaluate(score)) {
            is GradeResult.Distinction -> "🏆 Distinction: ${r.score}"
            is GradeResult.Pass        -> "✅ Pass: ${r.score}"
            is GradeResult.Fail        -> "❌ Fail: ${r.score}"
        }
        println(result)
    }

    // Test food app domain
    val item1 = FoodItem(1, "Beef Pho", 8.50)
    val item2 = FoodItem(2, "Spring Rolls", 4.00, isVegetarian = true)
    println(item1.describe())
    println(item2.describe())

    val order = FoodOrder(1, listOf(item1, item2))
    println(order.describe())
    order.status = OrderStatus.Delivered
    println(order.describe())
}