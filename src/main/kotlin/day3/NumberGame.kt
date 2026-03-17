package day3

// ──────────────────────────────────────────────────────────────────────────────
// NumberGame.kt — Day 3: Control Flow & Functions
// ──────────────────────────────────────────────────────────────────────────────

const val MAX_ATTEMPTS = 7

fun getHint(guess: Int, secret: Int): String = when {
    guess < secret -> "TOO_LOW"
    guess > secret -> "TOO_HIGH"
    else           -> "CORRECT"
}

fun playGame(secret: Int) {
    var attempts = 0

    while (attempts < MAX_ATTEMPTS) {
        print("Guess #${attempts + 1}: ")
        val input = readLine()?.trim()?.toIntOrNull()

        if (input == null) {
            println("⚠️ Please enter a valid number.")
            continue
        }

        attempts++

        when (getHint(input, secret)) {
            "TOO_LOW"  -> println("📉 Too low! Try again.")
            "TOO_HIGH" -> println("📈 Too high! Try again.")
            "CORRECT"  -> {
                println("🎉 Correct! You guessed it in $attempts attempt(s)!")
                return
            }
        }
    }

    println("💀 Game over! The number was $secret.")
}

fun main() {
    val secret = (1..100).random()
    println("🎮 Welcome to the Number Guessing Game!")
    println("I picked a number between 1 and 100. You have $MAX_ATTEMPTS attempts.")
    playGame(secret)
}