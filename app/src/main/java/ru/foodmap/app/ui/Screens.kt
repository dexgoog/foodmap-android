package ru.foodmap.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.foodmap.app.data.Category
import ru.foodmap.app.data.Fodmap
import ru.foodmap.app.data.FoodDatabase
import ru.foodmap.app.data.Level
import ru.foodmap.app.data.Product
import ru.foodmap.app.ui.theme.levelStyle

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CategoriesScreen(
    onCategoryClick: (Category) -> Unit,
    onSearchClick: () -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Text(
                    text = "FODMAP справочник",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "${FoodDatabase.products.size} продуктов · выберите категорию",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .clip(RoundedCornerShape(26.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .clickable(onClick = onSearchClick)
                        .padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = "Найти продукт…",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.height(6.dp))
            }
        }
        items(Category.entries.toList(), key = { it.name }) { category ->
            CategoryCard(category = category, onClick = { onCategoryClick(category) })
        }
    }
}

@Composable
private fun CategoryCard(category: Category, onClick: () -> Unit) {
    val counts = remember(category) { FoodDatabase.countByLevel(category) }
    ElevatedCard(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Text(text = category.emoji, fontSize = 30.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                text = category.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${FoodDatabase.count(category)} продуктов",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                LevelDot(Level.LOW)
                Spacer(Modifier.width(4.dp))
                Text("${counts[Level.LOW] ?: 0}", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.width(10.dp))
                LevelDot(Level.MODERATE)
                Spacer(Modifier.width(4.dp))
                Text("${counts[Level.MODERATE] ?: 0}", style = MaterialTheme.typography.labelMedium)
                Spacer(Modifier.width(10.dp))
                LevelDot(Level.HIGH)
                Spacer(Modifier.width(4.dp))
                Text("${counts[Level.HIGH] ?: 0}", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun LevelDot(level: Level) {
    Box(
        modifier = Modifier
            .size(9.dp)
            .clip(CircleShape)
            .background(levelStyle(level).fg)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(
    category: Category,
    onBack: () -> Unit,
    onProductClick: (Product) -> Unit
) {
    var filter by rememberSaveable(category.name) { mutableStateOf<String?>(null) }
    val all = remember(category) { FoodDatabase.inCategory(category) }
    val selectedLevel = filter?.let { runCatching { Level.valueOf(it) }.getOrNull() }
    val products = remember(all, selectedLevel) {
        if (selectedLevel == null) all else all.filter { it.level == selectedLevel }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Text(
                    text = "${category.emoji} ${category.title}",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedLevel == null,
                onClick = { filter = null },
                label = { Text("Все ${all.size}") }
            )
            Level.entries.forEach { level ->
                val count = all.count { it.level == level }
                FilterChip(
                    selected = selectedLevel == level,
                    onClick = {
                        filter = if (selectedLevel == level) null else level.name
                    },
                    label = { Text("${level.label} $count") }
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        if (products.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "В этой категории пока нет продуктов с таким уровнем",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(32.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(products, key = { it.id }) { product ->
                    ProductCard(product = product, onClick = { onProductClick(product) })
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(onProductClick: (Product) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val results = remember(query) { FoodDatabase.search(query) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Поиск продукта",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Например: яблоко, чеснок, milk") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { query = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Очистить")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() })
        )
        Spacer(Modifier.height(12.dp))
        when {
            query.isBlank() -> {
                Text(
                    text = "Начните вводить название — поиск работает по русским и английским названиям. Например:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                val hints = remember {
                    listOf("Яблоко", "Чеснок", "Молоко", "Хлеб", "Овсянка", "Авокадо", "Лосось", "Мёд", "Кешью", "Кофе")
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    hints.forEach { hint ->
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.clip(RoundedCornerShape(50)).clickable { query = hint }
                        ) {
                            Text(
                                text = hint,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
            results.isEmpty() -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 48.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🔍", fontSize = 40.sp)
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "Ничего не найдено",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Попробуйте другое название или проверьте раскладку клавиатуры. Поиск понимает и русские, и английские названия.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
            else -> {
                Text(
                    text = "Найдено: ${results.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(results, key = { it.id }) { product ->
                        ProductCard(product = product, onClick = { onProductClick(product) })
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(product: Product, onBack: () -> Unit) {
    val style = levelStyle(product.level)
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "${product.category.emoji} ${product.category.title}",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = product.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(14.dp))

            Surface(
                color = style.bg,
                contentColor = style.fg,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = style.emoji, fontSize = 28.sp)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "${product.level.label} FODMAP",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = levelExplanation(product.level),
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    if (product.portion.isNotBlank()) {
                        Spacer(Modifier.height(12.dp))
                        HorizontalDivider(color = style.fg.copy(alpha = 0.25f))
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = "Порция",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = product.portion,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            if (product.fodmaps.isNotEmpty()) {
                Spacer(Modifier.height(20.dp))
                SectionTitle(
                    if (product.level == Level.LOW) "FODMAP-компоненты (в небольшом количестве)"
                    else "FODMAP-компоненты"
                )
                Spacer(Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 1.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        product.fodmaps.forEach { FodmapRow(it) }
                    }
                }
            }

            if (product.note.isNotBlank()) {
                Spacer(Modifier.height(20.dp))
                SectionTitle("Важно знать")
                Spacer(Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = product.note,
                        modifier = Modifier.padding(14.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            if (product.aliases.isNotEmpty()) {
                Spacer(Modifier.height(20.dp))
                SectionTitle("Другие названия")
                Spacer(Modifier.height(6.dp))
                Text(
                    text = product.aliases.joinToString(", "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(Modifier.height(24.dp))
            Text(
                text = "Справочная информация, не заменяет консультацию врача или диетолога. Индивидуальная переносимость может отличаться.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(28.dp))
        }
    }
}

private fun levelExplanation(level: Level): String = when (level) {
    Level.LOW -> "В указанной порции продукт низкий по FODMAP."
    Level.MODERATE -> "FODMAP-компоненты есть — важна порция."
    Level.HIGH -> "В обычной порции много FODMAP-компонентов."
}

@Composable
fun InfoScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Text(
            text = "О FODMAP",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "FODMAP — это группа короткоцепочечных углеводов, которые плохо всасываются в тонкой кишке и сбраживаются бактериями толстой кишки. У людей с синдромом раздражённого кишечника (СРК) они могут вызывать вздутие, боль, газы и изменения стула.",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "Низко-FODMAP диета — это трёхэтапный протокол: строгая фаза (2–6 недель), этап повторных введений для поиска своих триггеров и персональная долгосрочная диета. Проводить её лучше под наблюдением врача или диетолога.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(20.dp))
        SectionTitle("Как обозначаются продукты")
        Spacer(Modifier.height(8.dp))
        VerdictLegend()

        Spacer(Modifier.height(20.dp))
        SectionTitle("Что означают буквы FODMAP")
        Spacer(Modifier.height(4.dp))
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Fodmap.entries.forEach { FodmapRow(it) }
            }
        }

        Spacer(Modifier.height(20.dp))
        SectionTitle("Источники")
        Spacer(Modifier.height(8.dp))
        val sources = remember {
            listOf(
                "Monash University (Австралия) — исследователи, которые ввели понятие FODMAP и ведут официальный справочник продуктов и приложение Monash FODMAP.",
                "FODMAP Food List (обновление 2022) — открытый список продуктов с высоким и низким содержанием FODMAP в переводе НСОИМ (mcrbm.com).",
                "Клинические памятки по низко-FODMAP диете (Monash University, FODMAP Friendly) — порции и состав FODMAP-компонентов."
            )
        }
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                sources.forEachIndexed { index, source ->
                    Row(modifier = Modifier.padding(vertical = 5.dp)) {
                        Text("•", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(8.dp))
                        Text(source, style = MaterialTheme.typography.bodyMedium)
                    }
                    if (index != sources.lastIndex) {
                        Spacer(Modifier.height(4.dp))
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        SectionTitle("Важно")
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Справочник носит информационный характер и не является медицинской рекомендацией. Порции указаны ориентировочно по усреднённым данным; переносимость индивидуальна. При симптомах СРК или других заболеваниях ЖКТ обратитесь к врачу.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Версия 1.0 · офлайн-справочник",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(32.dp))
    }
}

@Composable
private fun VerdictLegend() {
    val levels = listOf(
        Level.LOW to "Мало FODMAP — продукт подходит в обычной порции (или в указанной).",
        Level.MODERATE to "Умеренно — содержит FODMAP-компоненты, но переносится в ограниченной порции.",
        Level.HIGH to "Много FODMAP — на строгой фазе лучше исключить."
    )
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        levels.forEach { (level, text) ->
            val style = levelStyle(level)
            Surface(
                color = style.bg,
                contentColor = style.fg,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = style.emoji, fontSize = 18.sp)
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = text,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
