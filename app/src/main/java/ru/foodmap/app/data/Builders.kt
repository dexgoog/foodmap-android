package ru.foodmap.app.data

internal fun splitAliases(s: String): List<String> =
    s.split("|").map { it.trim() }.filter { it.isNotEmpty() }

internal fun low(
    name: String,
    aliases: String,
    cat: Category,
    vararg f: Fodmap,
    portion: String = "",
    note: String = ""
) = Product(
    name = name, aliases = splitAliases(aliases), category = cat,
    level = Level.LOW, fodmaps = f.toList(), portion = portion, note = note
)

internal fun mod(
    name: String,
    aliases: String,
    cat: Category,
    vararg f: Fodmap,
    portion: String = "",
    note: String = ""
) = Product(
    name = name, aliases = splitAliases(aliases), category = cat,
    level = Level.MODERATE, fodmaps = f.toList(), portion = portion, note = note
)

internal fun high(
    name: String,
    aliases: String,
    cat: Category,
    vararg f: Fodmap,
    portion: String = "",
    note: String = ""
) = Product(
    name = name, aliases = splitAliases(aliases), category = cat,
    level = Level.HIGH, fodmaps = f.toList(), portion = portion, note = note
)
