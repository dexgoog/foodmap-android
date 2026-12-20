package ru.foodmap.app.data

import ru.foodmap.app.data.Category.SWEETS
import ru.foodmap.app.data.Fodmap.*

internal fun sweetProducts(): List<Product> = listOf(
    low("Сахар белый (сахароза)", "sugar|sucrose|сахар", SWEETS, portion = "умеренно (до 4 ст. л. в день)"),
    high("Мёд", "honey", SWEETS, FRUCTOSE),
    high("Сироп агавы", "agave syrup|agave nectar", SWEETS, FRUCTOSE),
    high("Кукурузный сироп (HFCS)", "high fructose corn syrup|corn syrup", SWEETS, FRUCTOSE, note = "Часто встречается в газировке, соусах, сладостях и батончиках."),
    high("Фруктоза", "fructose|фруктоза", SWEETS, FRUCTOSE),
    high("Сорбит (E420)", "sorbitol|E420", SWEETS, POLYOLS, SORBITOL),
    high("Ксилит (E967)", "xylitol|E967", SWEETS, POLYOLS, note = "Берёзовый сахар — частый подсластитель «без сахара»."),
    high("Маннит (E421)", "mannitol|E421", SWEETS, POLYOLS, MANNITOL),
    high("Мальтит (E965)", "maltitol|E965", SWEETS, POLYOLS),
    high("Изомальт (E953)", "isomalt|E953", SWEETS, POLYOLS),
    low("Эритрит (E968)", "erythritol|E968|эритрит", SWEETS, portion = "умеренно", note = "Плохо ферментируется бактериями, но в больших количествах может давать вздутие."),
    low("Стевия", "stevia", SWEETS, portion = "по вкусу"),
    low("Аспартам (E951)", "aspartame|E951", SWEETS),
    low("Сукралоза (E955)", "sucralose|E955", SWEETS),
    low("Ацесульфам К (E950)", "acesulfame potassium|acesulfame K|E950", SWEETS),
    low("Сахарин (E954)", "saccharin|E954", SWEETS),
    low("Кленовый сироп", "maple syrup", SWEETS, portion = "до 2 ст. л."),
    low("Рисовый солодовый сироп", "rice malt syrup|brown rice syrup", SWEETS, portion = "до 2 ст. л."),
    low("Глюкозный сироп", "glucose syrup", SWEETS, portion = "до 2 ст. л."),
    low("Шоколад тёмный", "dark chocolate", SWEETS, portion = "до 30 г (3–5 долек)"),
    low("Шоколад молочный", "milk chocolate", SWEETS, LACTOSE, portion = "до 20 г (3–4 дольки)"),
    low("Шоколад белый", "white chocolate", SWEETS, LACTOSE, portion = "до 20 г (3–4 дольки)"),
    low("Какао-порошок", "cocoa powder|cacao", SWEETS, portion = "до 1 ст. л. (5 г)"),
    low("Варенье клубничное", "strawberry jam", SWEETS, portion = "до 1 ст. л.", note = "Проверяйте состав: без яблочного пюре и фруктозного сиропа."),
    low("Варенье малиновое", "raspberry jam", SWEETS, portion = "до 2 ст. л."),
    low("Мармелад", "marmalade", SWEETS, portion = "до 1 ст. л."),
    high("Варенье яблочное, грушевое, абрикосовое", "apple jam|apricot jam|jam", SWEETS, FRUCTOSE, SORBITOL),
    high("Жевательная резинка без сахара", "sugar-free gum|chewing gum", SWEETS, POLYOLS, note = "Если в составе сорбит, ксилит или маннит."),
    high("Конфеты без сахара", "sugar-free candy|sugar-free sweets", SWEETS, POLYOLS),
    high("Патока (меласса)", "molasses|black treacle", SWEETS, FRUCTOSE),
    low("Тёмный шоколад с орехами", "dark chocolate with nuts", SWEETS, portion = "до 30 г", note = "Без кешью и фисташек в составе.")
)
