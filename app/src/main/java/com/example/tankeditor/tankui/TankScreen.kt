package com.example.tankeditor.tankui

import android.content.Context
import org.json.JSONArray

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment

@Composable
fun TankScreen() {

    val context = LocalContext.current

    val preferences = remember {
        context.getSharedPreferences(
            "tank_data",
            Context.MODE_PRIVATE
        )
    }

    val images = remember {
        (1..5).mapNotNull { number ->
            val id = context.resources.getIdentifier(
                "tank_$number",
                "drawable",
                context.packageName
            )

            if (id != 0) id else null
        }
    }


    var name by rememberSaveable {
        mutableStateOf(
            preferences.getString("name", "Sherman II") ?: "Sherman II"
        )
    }


    var description by rememberSaveable {
        mutableStateOf(
            preferences.getString("description", "Средний танк") ?: "Средний танк"
        )
    }


    var rating by rememberSaveable {
        mutableStateOf(
            preferences.getString("rating", "3.7") ?: "3.7"
        )
    }


    var photoIndex by rememberSaveable {
        mutableIntStateOf(preferences.getInt("photo", 0))
    }

    val safePhotoIndex = photoIndex.coerceIn(
        0,
        (images.size - 1).coerceAtLeast(0)
    )

    val currentImage = images.getOrNull(safePhotoIndex)

    var firepower by rememberSaveable {
        mutableIntStateOf(preferences.getInt("firepower", 6))
    }

    var armor by rememberSaveable {
        mutableIntStateOf(preferences.getInt("armor", 3))
    }

    var mobility by rememberSaveable {
        mutableIntStateOf(preferences.getInt("mobility", 5))
    }

    val totalPoints = firepower + armor + mobility


    val inventory = remember {
        val list = mutableStateListOf<String>()

        val savedInventory = preferences.getString("inventory", null)

        if (savedInventory == null) {

            list.add("Ранг 2")
            list.add("Страна: Британия")
            list.add("Стоимость: 32,000 SL")


            preferences.edit()
                .putString(
                    "inventory",
                    JSONArray(list.toList()).toString()
                )
                .apply()

        } else {

            try {
                val savedItems = JSONArray(savedInventory)

                for (i in 0 until savedItems.length()) {
                    list.add(savedItems.getString(i))
                }

            } catch (_: Exception) {
                list.clear()
            }
        }

        list
    }

    var newItem by rememberSaveable {
        mutableStateOf("")
    }


    fun saveInventory() {
        preferences.edit()
            .putString(
                "inventory",
                JSONArray(inventory.toList()).toString()
            )
            .apply()
    }

    fun saveStat(key: String, value: Int) {
        preferences.edit()
            .putInt(key, value)
            .apply()
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        item {
            Column {
                Text(
                    text = "Tank Editor",
                    style = MaterialTheme.typography.headlineSmall
                )
            }
        }


        item {
            TankPreviewCard(
                name = name,
                description = description,
                rating = rating,
                imageId = currentImage
            )
        }

        item {
            Button(
                onClick = {
                    photoIndex = (safePhotoIndex + 1) % images.size

                    preferences.edit()
                        .putInt("photo", photoIndex)
                        .apply()
                },
                enabled = images.size > 1
            ) {
                Text("Сменить фото")
            }
        }

        item {
            Text(
                text = "ДАННЫЕ ТЕХНИКИ",
                style = MaterialTheme.typography.titleMedium
            )

            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it

                    preferences.edit()
                        .putString("name", it)
                        .apply()
                },
                label = { Text("Название") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it

                    preferences.edit()
                        .putString("description", it)
                        .apply()
                },
                label = { Text("Описание") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = rating,
                onValueChange = {
                    rating = it

                    preferences.edit()
                        .putString("rating", it)
                        .apply()
                },
                label = { Text("Боевой рейтинг") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        item {
            TankStatsSection(
                firepower = firepower,
                armor = armor,
                mobility = mobility,
                totalPoints = totalPoints,

                onFirepowerChange = {
                    firepower = it
                    saveStat("firepower", it)
                },

                onArmorChange = {
                    armor = it
                    saveStat("armor", it)
                },

                onMobilityChange = {
                    mobility = it
                    saveStat("mobility", it)
                }
            )
        }

        item {
            Text(
                text = "ИНВЕНТАРЬ / ЗАМЕТКИ",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                OutlinedTextField(
                    value = newItem,
                    onValueChange = {
                        newItem = it
                    },
                    label = { Text("Новый элемент") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        val item = newItem.trim()

                        if (item.isNotEmpty()) {
                            inventory.add(item)
                            saveInventory()
                            newItem = ""
                        }
                    },
                    enabled = newItem.isNotBlank()
                ) {
                    Text("+")
                }
            }
        }

        items(inventory) { item ->
            InventoryRow(
                item = item,
                onDelete = {
                    inventory.remove(item)
                    saveInventory()
                }
            )
        }

        item {
            if (inventory.isEmpty()) {
                Text(
                    text = "Список пока пуст",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TankScreenPreview() {
    Theme {
        TankPreviewCard(
            name = "",
            description = "",
            rating = "",
            imageId = null
        )
    }
}
