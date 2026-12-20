package ru.foodmap.app.data

import ru.foodmap.app.data.Category.DRINKS
import ru.foodmap.app.data.Category.SUPPLEMENTS
import ru.foodmap.app.data.Fodmap.*

internal fun drinkProducts(): List<Product> = listOf(
    low("Кофе чёрный", "coffee|brewed coffee|кофе", DRINKS, portion = "до 250 мл (1 чашка)"),
    low("Кофе эспрессо", "espresso", DRINKS, portion = "до 2 шотов"),
    low("Кофе растворимый", "instant coffee", DRINKS, portion = "до 250 мл"),
    low("Кофе с безлактозным молоком", "coffee with lactose-free milk", DRINKS, portion = "до 250 мл"),
    high("Латте, капучино на обычном молоке", "latte|cappuccino|капучино", DRINKS, LACTOSE, note = "Большая порция обычного молока — много лактозы. На безлактозном или соевом (из белка) молоке — можно."),
    low("Чай чёрный некрепкий", "black tea|черный чай", DRINKS, portion = "до 250 мл", note = "Очень крепко заваренный чай может содержать больше фруктанов."),
    low("Чай зелёный", "green tea|зеленый чай", DRINKS, portion = "до 250 мл"),
    low("Чай белый", "white tea", DRINKS, portion = "до 250 мл"),
    low("Чай мятный", "peppermint tea|мята чай", DRINKS, portion = "до 250 мл"),
    high("Чай из ромашки", "chamomile tea|ромашковый чай", DRINKS, FRUCTANS),
    high("Чай из фенхеля", "fennel tea", DRINKS, FRUCTANS),
    high("Чай из одуванчика", "dandelion tea", DRINKS, FRUCTANS),
    high("Чай с сушёными фруктами и ягодами", "fruit tea|ягодный чай", DRINKS, FRUCTOSE, SORBITOL, note = "Яблоко, груша, изюм, шиповник в составе."),
    low("Сок апельсиновый", "orange juice", DRINKS, portion = "до 125 мл", note = "Больше стакана — много фруктозы."),
    high("Сок яблочный", "apple juice", DRINKS, FRUCTOSE, SORBITOL),
    high("Сок грушевый", "pear juice", DRINKS, FRUCTOSE, SORBITOL),
    high("Сок манговый", "mango juice", DRINKS, FRUCTOSE),
    low("Сок томатный", "tomato juice", DRINKS, portion = "до 150 мл"),
    mod("Кокосовая вода", "coconut water", DRINKS, FRUCTOSE, portion = "до 100 мл", note = "В больших количествах содержит много фруктозы и сорбитола."),
    low("Кола", "cola|coke", DRINKS, portion = "до 250 мл", note = "В больших количествах кукурузный сироп даёт много фруктозы."),
    low("Лимонад без фруктозы", "lemonade", DRINKS, portion = "до 250 мл", note = "Проверяйте состав: без кукурузного сиропа и яблочного сока."),
    high("Спортивные напитки", "sports drinks|isotonic", DRINKS, FRUCTOSE),
    low("Вино белое сухое", "white wine", DRINKS, portion = "до 1 бокала (150 мл)"),
    low("Вино красное сухое", "red wine", DRINKS, portion = "до 1 бокала (150 мл)"),
    low("Шампанское (сухое)", "champagne|sparkling wine", DRINKS, portion = "до 1 бокала (150 мл)"),
    low("Водка", "vodka", DRINKS, portion = "до 1 порции (30–40 мл)"),
    low("Виски", "whisky|whiskey", DRINKS, portion = "до 1 порции (30–40 мл)"),
    low("Джин", "gin", DRINKS, portion = "до 1 порции (30–40 мл)"),
    low("Пиво", "beer", DRINKS, portion = "до 1 бутылки (330 мл)", note = "Больше бутылки — фруктаны и ГОС из ячменя."),
    high("Ром", "rum", DRINKS, FRUCTOSE, note = "Из мелассы; сладкие ромы особенно богаты фруктозой."),
    high("Сидр яблочный", "cider", DRINKS, FRUCTOSE, SORBITOL),
    high("Сладкие ликёры", "liqueur", DRINKS, FRUCTOSE)
)

internal fun supplementProducts(): List<Product> = listOf(
    high("Инулин", "inulin", SUPPLEMENTS, FRUCTANS, note = "Часто добавляют в «пребиотические» йогурты, батончики, протеин и БАДы."),
    high("Фруктоолигосахариды (ФОС)", "fructooligosaccharides|FOS", SUPPLEMENTS, FRUCTANS),
    high("Олигофруктоза", "oligofructose", SUPPLEMENTS, FRUCTANS),
    high("Галактоолигосахариды (ГОС)", "galactooligosaccharides|GOS", SUPPLEMENTS, GOS),
    high("Сироп топинамбура", "jerusalem artichoke syrup|yacon syrup", SUPPLEMENTS, FRUCTANS, note = "Концентрированный источник инулина."),
    high("Сывороточный протеин (концентрат)", "whey protein concentrate", SUPPLEMENTS, LACTOSE),
    low("Сывороточный протеин (изолят)", "whey protein isolate", SUPPLEMENTS, portion = "до 30 г", note = "В изоляте почти нет лактозы."),
    low("Соевый протеин (изолят)", "soy protein isolate", SUPPLEMENTS, portion = "до 30 г"),
    low("Рисовый протеин", "rice protein", SUPPLEMENTS, portion = "до 30 г"),
    low("Желатин", "gelatin|желатин", SUPPLEMENTS, portion = "по инструкции"),
    low("Пищевые дрожжи", "nutritional yeast", SUPPLEMENTS, portion = "до 2 ст. л."),
    low("Разрыхлитель теста", "baking powder", SUPPLEMENTS, portion = "по рецепту"),
    low("Пищевая сода", "baking soda", SUPPLEMENTS, portion = "по рецепту"),
    low("Глицерин (E422)", "glycerin|glycerol|E422", SUPPLEMENTS),
    low("Ксантановая камедь", "xanthan gum", SUPPLEMENTS, portion = "в обычных количествах"),
    low("Псиллиум (шелуха подорожника)", "psyllium|psyllium husk", SUPPLEMENTS, portion = "до 1 ст. л.", note = "Начинайте с небольшой порции и пейте достаточно воды."),
    low("Семена пажитника", "fenugreek", SUPPLEMENTS, portion = "до 1/2 ч. л.")
)
