package day2

// ──────────────────────────────────────────────────────────────────────────────
// COMMIT: fix: resolve NPE in formatProduct anti-patterns
//
// WHAT I FIXED:
//   - Line 16: val name = product!!.name!!   → used !! twice (dangerous)
//   - Line 17: val price = product!!.price!! → used !! twice (dangerous)
//   - Line 18: "$name costs $" + price.toString() → unsafe string concatenation
//
// ERRORS I GOT:
//   - !! forces a nullable to be non-null — if product, name, or price is null,
//     !! throws a KotlinNullPointerException immediately with no fallback
//   - formatProduct(null) → crash on product!!
//   - formatProduct(Product(null, null)) → crash on name!! and price!!
//
// HOW I SOLVED IT:
//   1. Replaced product!!.name!! → product?.name ?: "Unknown product"
//      - ?. safely accesses name only if product is not null
//      - ?: provides fallback "Unknown product" if name is null
//   2. Replaced product!!.price!! → product?.price ?: 0.0
//      - Same pattern — safe access with 0.0 as fallback
//   3. Replaced string concatenation → "$name costs $$price"
//      - Kotlin String template is cleaner and safer than + concatenation
// ──────────────────────────────────────────────────────────────────────────────

data class Product(val name: String?, val price: Double?)

fun formatProduct(product: Product?): String {
    val name = product?.name ?: "Unknown product"
    val price = product?.price ?: 0.0
    return "$name costs $$price"
}

fun main() {
    val p1 = Product("Laptop", 999.0)
    val p2 = Product(null, null)
    val p3: Product? = null

    println(formatProduct(p1))
    println(formatProduct(p2))
    println(formatProduct(p3))
}