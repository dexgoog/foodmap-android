package ru.foodmap.app.data

enum class Level(val label: String) {
    LOW("Мало"),
    MODERATE("Умеренно"),
    HIGH("Много")
}

enum class Category(val title: String, val emoji: String, val subtitle: String) {
    VEGETABLES("Овощи и зелень", "🥦", "Свежие, замороженные, консервированные"),
    FRUITS("Фрукты и ягоды", "🍎", "Свежие и сушёные"),
    DAIRY("Молочное и заменители", "🥛", "Молоко, сыры, растительные аналоги"),
    GRAINS("Крупы, хлеб, макароны", "🌾", "Зерновые, мука, выпечка"),
    LEGUMES("Бобовые", "🫘", "Фасоль, горох, чечевица, соя"),
    NUTS("Орехи и семена", "🥜", "Орехи, пасты, семечки"),
    PROTEIN("Мясо, рыба, яйца", "🍗", "Белковые продукты"),
    SWEETS("Сладкое и подсластители", "🍫", "Сахар, мёд, шоколад, сиропы"),
    SAUCES("Соусы, приправы, масла", "🫙", "Приправы, специи, заправки"),
    DRINKS("Напитки", "🥤", "Кофе, чай, соки, алкоголь"),
    SUPPLEMENTS("Добавки и прочее", "💊", "Пребиотики, протеин, добавки")
}

enum class Fodmap(
    val letter: String,
    val label: String,
    val description: String
) {
    FRUCTOSE(
        "F",
        "Фруктоза",
        "Избыток свободной фруктозы. Встречается в фруктах, мёде, кукурузном сиропе и сладких напитках."
    ),
    LACTOSE(
        "D",
        "Лактоза",
        "Молочный сахар. В молоке, йогурте, мягких сырах, мороженом и сгущёнке."
    ),
    FRUCTANS(
        "O",
        "Фруктаны",
        "Цепочки фруктозы. Пшеница, рожь, ячмень, лук, чеснок, инулин и многие готовые продукты."
    ),
    GOS(
        "O",
        "ГОС",
        "Галактоолигосахариды. Бобовые, чечевица, зелёный горошек, кешью, фисташки."
    ),
    SORBITOL(
        "P",
        "Сорбитол",
        "Сахарный спирт (полиол). Яблоки, груши, сливы, абрикосы, авокадо, «безсахарные» сладости."
    ),
    MANNITOL(
        "P",
        "Маннитол",
        "Сахарный спирт (полиол). Грибы, цветная капуста, сельдерей."
    ),
    POLYOLS(
        "P",
        "Полиолы",
        "Сахарные спирты: сорбит, ксилит, мальтит, маннит. Жвачки, конфеты и сиропы без сахара."
    )
}

data class Product(
    val id: Int = 0,
    val name: String,
    val aliases: List<String>,
    val category: Category,
    val level: Level,
    val fodmaps: List<Fodmap>,
    val portion: String = "",
    val note: String = ""
) {
    val searchText: String =
        (listOf(name) + aliases).joinToString(" ").lowercase().replace('ё', 'е')

    fun matches(query: String): Boolean {
        val q = query.lowercase().replace('ё', 'е').trim()
        if (q.isEmpty()) return true
        val words = q.split(Regex("\\s+")).filter { it.isNotEmpty() }
        return words.all { searchText.contains(it) }
    }
}
