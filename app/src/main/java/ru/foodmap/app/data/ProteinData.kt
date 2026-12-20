package ru.foodmap.app.data

import ru.foodmap.app.data.Category.PROTEIN
import ru.foodmap.app.data.Fodmap.*

internal fun proteinProducts(): List<Product> = listOf(
    low("Говядина", "beef", PROTEIN, portion = "обычная порция", note = "Чистое мясо не содержит FODMAP. Важны маринад и панировка."),
    low("Свинина", "pork", PROTEIN, portion = "обычная порция", note = "Чистое мясо без маринада и соуса."),
    low("Курица", "chicken", PROTEIN, portion = "обычная порция"),
    low("Индейка", "turkey", PROTEIN, portion = "обычная порция"),
    low("Баранина", "lamb|ягненок", PROTEIN, portion = "обычная порция"),
    low("Телятина", "veal", PROTEIN, portion = "обычная порция"),
    low("Ветчина", "ham", PROTEIN, portion = "до 2 ломтиков", note = "Проверяйте состав: лук, чеснок, пшеница, инулин."),
    low("Бекон", "bacon", PROTEIN, portion = "до 2 полосок", note = "Без добавок лука и чеснока."),
    high("Колбаса, сосиски", "sausage|sausages|salami|колбаса", PROTEIN, FRUCTANS, GOS, note = "Часто содержат лук, чеснок и пшеницу. Читайте состав: чистые мясные колбаски могут быть низкими по FODMAP."),
    low("Треска", "cod", PROTEIN, portion = "обычная порция"),
    low("Минтай", "pollock|hake", PROTEIN, portion = "обычная порция"),
    low("Лосось", "salmon", PROTEIN, portion = "обычная порция"),
    low("Тунец", "tuna", PROTEIN, portion = "обычная порция", note = "Консервированный — в собственном соку или масле без добавок."),
    low("Сельдь", "herring", PROTEIN, portion = "обычная порция", note = "Проверяйте состав маринада."),
    low("Креветки", "shrimp|prawns", PROTEIN, portion = "обычная порция"),
    low("Мидии", "mussels", PROTEIN, portion = "обычная порция"),
    low("Устрицы", "oysters", PROTEIN, portion = "обычная порция"),
    low("Кальмар", "squid|calamari", PROTEIN, portion = "обычная порция"),
    low("Краб", "crab", PROTEIN, portion = "обычная порция", note = "Крабовые палочки — это переработанный продукт с пшеницей и добавками, проверяйте состав."),
    low("Яйца", "eggs|egg|яйцо", PROTEIN, portion = "без ограничений", note = "Не содержат FODMAP."),
    low("Форель", "trout", PROTEIN, portion = "обычная порция")
)
