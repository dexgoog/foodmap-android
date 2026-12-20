package ru.foodmap.app.data

import java.text.Collator
import java.util.Locale

object FoodDatabase {

    private val ruCollator: Collator = Collator.getInstance(Locale("ru")).apply {
        strength = Collator.PRIMARY
    }

    val products: List<Product> = (
        vegetableProducts() +
            fruitProducts() +
            dairyProducts() +
            grainProducts() +
            legumeProducts() +
            nutProducts() +
            proteinProducts() +
            sweetProducts() +
            sauceProducts() +
            drinkProducts() +
            supplementProducts()
        ).mapIndexed { index, product -> product.copy(id = index) }

    private val byCategory: Map<Category, List<Product>> = products
        .groupBy { it.category }
        .mapValues { (_, list) -> list.sortedWith(compareBy(ruCollator) { it.name }) }

    fun inCategory(category: Category): List<Product> = byCategory[category].orEmpty()

    fun count(category: Category): Int = byCategory[category]?.size ?: 0

    fun countByLevel(category: Category): Map<Level, Int> =
        inCategory(category).groupingBy { it.level }.eachCount()

    fun get(id: Int): Product? = products.getOrNull(id)

    fun search(query: String): List<Product> {
        val q = query.trim()
        if (q.isEmpty()) return emptyList()
        val lower = q.lowercase().replace('ё', 'е')
        return products
            .filter { it.matches(q) }
            .sortedWith(
                compareBy<Product> { relevance(it, lower) }
                    .thenBy { levelRank(it.level) }
                    .thenBy(ruCollator) { it.name }
            )
    }

    private fun levelRank(level: Level): Int = when (level) {
        Level.LOW -> 0
        Level.MODERATE -> 1
        Level.HIGH -> 2
    }

    private fun relevance(product: Product, lowerQuery: String): Int {
        val name = product.name.lowercase().replace('ё', 'е')
        return when {
            name == lowerQuery -> 0
            name.startsWith(lowerQuery) -> 1
            name.split(' ', '-', '(', ')', ',').any { it.startsWith(lowerQuery) } -> 2
            name.contains(lowerQuery) -> 3
            else -> 4
        }
    }
}
