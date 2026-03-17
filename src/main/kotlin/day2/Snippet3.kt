package day2

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: fix: resolve NPE in getHorsepower chained access
//
// WHAT I FIXED:
//   - Line 17: return "HP: " + garage.primaryCar.engine.horsepower
//   - garage is Garage? (nullable)
//   - primaryCar is Car? (nullable)
//   - engine is Engine? (nullable)
//   - Chaining with regular . on nullable types causes NPE at every step
//
// ERROR I GOT:
//   - Kotlin compile errors (3 errors on same line):
//     "Only safe (?.) or non-null asserted (!!.) calls allowed on nullable
//      receiver of type Garage?"
//     "Only safe (?.) or non-null asserted (!!.) calls allowed on nullable
//      receiver of type Car?"
//     "Only safe (?.) or non-null asserted (!!.) calls allowed on nullable
//      receiver of type Engine?"
//
// HOW I SOLVED IT:
//   - Changed the entire chain to use ?. at each step:
//     garage?.primaryCar?.engine?.horsepower ?: "N/A"
//   - If ANY link in the chain is null, the whole expression returns null
//   - ?: "N/A" gives a safe fallback string instead of crashing
// ──────────────────────────────────────────────────────────────────────────────

data class Engine(val horsepower: Int)
data class Car(val engine: Engine?)
data class Garage(val primaryCar: Car?)

fun getHorsepower(garage: Garage?): String {
    return "HP: " + (garage?.primaryCar?.engine?.horsepower ?: "N/A")
}

fun main() {
    val emptyGarage = Garage(primaryCar = null)
    println(getHorsepower(emptyGarage))
    println(getHorsepower(null))
}