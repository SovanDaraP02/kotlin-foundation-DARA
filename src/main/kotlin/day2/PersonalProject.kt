package day2

// ──────────────────────────────────────────────────────────────────────────────
// PersonalProject.kt — Day 2: Apply Data Types to Your Domain
// ──────────────────────────────────────────────────────────────────────────────

data class Restaurant(
    val id: Int,
    val name: String,
    val cuisine: String?,
    val rating: Double?
)

data class MenuItem(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String?
)

data class Order(
    val id: Int,
    val restaurantName: String,
    val items: List<MenuItem>,
    val customerNote: String?
)

fun printRestaurantInfo(restaurant: Restaurant) {
    val cuisine = restaurant.cuisine ?: "Unknown cuisine"
    val rating = restaurant.rating ?: 0.0
    println("🍽️ ${restaurant.name} | Cuisine: $cuisine | Rating: $rating")
}

fun printMenuItemInfo(item: MenuItem) {
    val desc = item.description ?: "No description"
    println("🍜 ${item.name} | $${item.price} | $desc")
}

fun printOrderInfo(order: Order) {
    val note = order.customerNote ?: "No special requests"
    val total = order.items.sumOf { it.price }
    println("📦 Order #${order.id} from ${order.restaurantName} | Total: $${"%.2f".format(total)} | Note: $note")
}

fun main() {
    val restaurant = Restaurant(1, "Pho Saigon", "Vietnamese", 4.8)
    val item1 = MenuItem(1, "Beef Pho", 8.50, "Traditional noodle soup")
    val item2 = MenuItem(2, "Spring Rolls", 4.00, null)
    val order = Order(1, restaurant.name, listOf(item1, item2), "Extra chili please")

    printRestaurantInfo(restaurant)
    printMenuItemInfo(item1)
    printMenuItemInfo(item2)
    printOrderInfo(order)
}