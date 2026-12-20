package ru.foodmap.app.data

import ru.foodmap.app.data.Category.LEGUMES
import ru.foodmap.app.data.Category.NUTS
import ru.foodmap.app.data.Fodmap.*

internal fun legumeProducts(): List<Product> = listOf(
    mod("Чечевица отварная", "lentils|red lentils|green lentils|чечевица", LEGUMES, GOS, FRUCTANS, portion = "до 1/2 стакана (75 г) готовой", note = "Консервированная и хорошо промытая чечевица переносится легче."),
    mod("Нут отварной", "chickpeas|garbanzo beans|нут", LEGUMES, GOS, portion = "до 1/4 стакана (42 г)", note = "Консервированный нут промойте — часть ГОС уходит в воду."),
    high("Фасоль красная (кидни)", "kidney beans|red beans|красная фасоль", LEGUMES, GOS),
    high("Фасоль белая", "white beans|cannellini|белая фасоль", LEGUMES, GOS),
    mod("Фасоль чёрная", "black beans|черная фасоль", LEGUMES, GOS, portion = "до 45 г (3 ст. л.)"),
    high("Горох сушёный (колотый)", "split peas|dried peas|горох", LEGUMES, GOS),
    high("Соевые бобы", "soybeans|soya beans|соевые бобы", LEGUMES, GOS),
    high("Бобы (конские)", "broad beans|fava beans|бобы", LEGUMES, GOS),
    high("Маш (бобы мунг)", "mung beans|маш", LEGUMES, GOS),
    high("Фалафель", "falafel", LEGUMES, GOS, FRUCTANS),
    low("Тофу твёрдый", "firm tofu|tofu|тофу", LEGUMES, portion = "до 150 г", note = "Только твёрдый тофу из соевого белка. Шёлковый тофу может содержать больше ГОС."),
    low("Темпе", "tempeh", LEGUMES, portion = "до 100 г"),
    mod("Хумус", "hummus|houmous", LEGUMES, GOS, FRUCTANS, portion = "до 2 ст. л. (30 г)", note = "Содержит нут и обычно чеснок — больше 2 ст. л. уже много FODMAP."),
    mod("Эдамаме", "edamame|соевые бобы незрелые", LEGUMES, GOS, portion = "до 1/2 стакана (75 г)")
)

internal fun nutProducts(): List<Product> = listOf(
    low("Миндаль", "almonds|almond", NUTS, GOS, portion = "до 10 шт (12 г)", note = "20–30 миндалин — уже много ГОС."),
    high("Кешью", "cashews|cashew", NUTS, GOS, FRUCTANS, note = "Высокий FODMAP даже в небольшой горсти."),
    high("Фисташки", "pistachios|pistachio", NUTS, GOS, FRUCTANS),
    low("Грецкий орех", "walnuts|walnut", NUTS, portion = "до 10 половинок (30 г)"),
    low("Пекан", "pecans|pecan", NUTS, portion = "до 10 половинок (20 г)"),
    low("Фундук", "hazelnuts|hazelnut|лесной орех", NUTS, portion = "до 10 шт (15 г)", note = "Больше 15–20 шт — умеренно."),
    low("Бразильский орех", "brazil nuts|brazil nut", NUTS, portion = "до 10 шт (30 г)"),
    low("Кедровые орехи", "pine nuts", NUTS, portion = "до 1 ст. л. (15 г)"),
    low("Макадамия", "macadamia nuts|macadamia", NUTS, portion = "до 20 г (10 шт)"),
    low("Каштан", "chestnuts|chestnut", NUTS, portion = "до 1/2 стакана (75 г)"),
    low("Арахис", "peanuts|peanut|земляной орех", NUTS, portion = "до 32 шт (28 г)"),
    low("Арахисовая паста", "peanut butter", NUTS, portion = "до 2 ст. л. (50 г)"),
    low("Тахини (кунжутная паста)", "tahini|sesame paste", NUTS, portion = "до 2 ст. л. (30 г)"),
    low("Семена тыквы", "pumpkin seeds|pepitas", NUTS, portion = "до 1 ст. л. (10 г)"),
    low("Семена подсолнечника", "sunflower seeds", NUTS, portion = "до 1 ст. л. (10 г)"),
    low("Семена кунжута", "sesame seeds", NUTS, portion = "до 1 ст. л. (10 г)"),
    low("Семена чиа", "chia seeds", NUTS, portion = "до 2 ст. л. (24 г)"),
    low("Семена льна", "flax seeds|linseeds|льняное семя", NUTS, portion = "до 1 ст. л. (15 г)"),
    low("Семена мака", "poppy seeds", NUTS, portion = "до 1 ст. л. (10 г)"),
    low("Семена конопли", "hemp seeds|hemp hearts", NUTS, portion = "до 1 ст. л. (10 г)"),
    low("Семена укропа", "dill seeds", NUTS, portion = "до 1 ч. л."),
    low("Семена фенхеля", "fennel seeds", NUTS, FRUCTANS, portion = "до 1/2 ч. л.", note = "Чай из семян фенхеля — высокий FODMAP, а сами семена в малом количестве допустимы.")
)
