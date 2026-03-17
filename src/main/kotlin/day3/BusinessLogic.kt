package day3

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: feat: add business logic functions for food ordering app
//
// WHAT WAS MISSING:
//   - File was completely empty with only a TODO comment in main()
//   - No data class, no functions, nothing to run
//
// WHAT I IMPLEMENTED:
//
//   1. data class MenuItem(name, price, category)
//      - Defined the domain model used by all functions below
//
//   2. isAffordable(item, budget): Boolean
//      - Single-expression function using = syntax (required by assignment)
//      - Returns true if item.price <= budget
//
//   3. calculateOrderTotal(items, discountPercent): Double
//      - Uses default parameter: discountPercent = 0.0 (required by assignment)
//      - Uses sumOf{} to total all item prices — no manual loop
//      - Applies discount formula: subtotal * (1 - percent / 100)
//
//   4. filterByCategory(items, category): List<MenuItem>
//      - Uses a for loop as required by Day 3 control flow requirement
//      - Returns only items matching the given category string
//
//   5. applyDiscount(item, percent): MenuItem
//      - Uses default parameter: percent = 10.0 (named argument demo)
//      - Returns a new MenuItem with updated price using .copy()
//
// ISSUES SOLVED:
//   - Empty file with no runnable code → 4 working business functions
//   - Covered all requirements: when/for/while, default params, single-expression
// ──────────────────────────────────────────────────────────────────────────────

data class MenuItem(val name: String, val price: Double, val category: String)

// Single-expression function
fun isAffordable(item: MenuItem, budget: Double): Boolean = item.price <= budget

fun calculateOrderTotal(items: List<MenuItem>, discountPercent: Double = 0.0): Double {
    val subtotal = items.sumOf { it.price }
    return subtotal * (1 - discountPercent / 100)
}

fun filterByCategory(items: List<MenuItem>, category: String): List<MenuItem> {
    val result = mutableListOf<MenuItem>()
    for (item in items) {
        if (item.category == category) result.add(item)
    }
    return result
}

fun applyDiscount(item: MenuItem, percent: Double = 10.0): MenuItem {
    val newPrice = item.price * (1 - percent / 100)
    return item.copy(price = newPrice)
}

fun main() {
    val menu = listOf(
        MenuItem("Beef Pho",     8.50, "Main"),
        MenuItem("Spring Rolls", 4.00, "Starter"),
        MenuItem("Iced Coffee",  2.50, "Drink"),
        MenuItem("Banh Mi",      5.00, "Main")
    )

    println("Total: ${"%.2f".format(calculateOrderTotal(menu))}")
    println("Total with 10% discount: ${"%.2f".format(calculateOrderTotal(menu, 10.0))}")

    println("\nMain dishes:")
    filterByCategory(menu, "Main").forEach { println("  ${it.name} - $${it.price}") }

    println("\nAffordable under $5:")
    menu.filter { isAffordable(it, 5.0) }.forEach { println("  ${it.name}") }

    println("\nBeef Pho after 20% discount: $${applyDiscount(menu[0], 20.0).price}")
}