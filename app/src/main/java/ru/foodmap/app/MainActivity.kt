package ru.foodmap.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import ru.foodmap.app.data.Category
import ru.foodmap.app.data.FoodDatabase
import ru.foodmap.app.data.Product
import ru.foodmap.app.ui.CategoriesScreen
import ru.foodmap.app.ui.CategoryScreen
import ru.foodmap.app.ui.InfoScreen
import ru.foodmap.app.ui.ProductDetailScreen
import ru.foodmap.app.ui.SearchScreen
import ru.foodmap.app.ui.theme.FoodmapTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodmapTheme {
                FoodmapApp()
            }
        }
    }
}

@Composable
fun FoodmapApp() {
    var tab by rememberSaveable { mutableStateOf(0) }
    var categoryName by rememberSaveable { mutableStateOf<String?>(null) }
    var productId by rememberSaveable { mutableStateOf<Int?>(null) }

    val openProduct: (Product) -> Unit = { productId = it.id }

    BackHandler(enabled = productId != null || categoryName != null || tab != 0) {
        when {
            productId != null -> productId = null
            tab == 0 && categoryName != null -> categoryName = null
            tab != 0 -> tab = 0
        }
    }

    val product = productId?.let { FoodDatabase.get(it) }
    if (product != null) {
        ProductDetailScreen(product = product, onBack = { productId = null })
        return
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = tab == 0,
                    onClick = { tab = 0 },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
                    label = { Text("Категории") }
                )
                NavigationBarItem(
                    selected = tab == 1,
                    onClick = { tab = 1 },
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text("Поиск") }
                )
                NavigationBarItem(
                    selected = tab == 2,
                    onClick = { tab = 2 },
                    icon = { Icon(Icons.Default.Info, contentDescription = null) },
                    label = { Text("О FODMAP") }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (tab) {
                0 -> {
                    val category = categoryName?.let { name ->
                        runCatching { Category.valueOf(name) }.getOrNull()
                    }
                    if (category == null) {
                        CategoriesScreen(
                            onCategoryClick = { categoryName = it.name },
                            onSearchClick = { tab = 1 }
                        )
                    } else {
                        CategoryScreen(
                            category = category,
                            onBack = { categoryName = null },
                            onProductClick = openProduct
                        )
                    }
                }
                1 -> SearchScreen(onProductClick = openProduct)
                else -> InfoScreen()
            }
        }
    }
}
