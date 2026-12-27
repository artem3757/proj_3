package com.example.tankeditor.tankui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun TankPreviewCard(
    name: String,
    description: String,
    rating: String,
    imageId: Int?
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {

        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier.size(100.dp)
            ) {

                if (imageId != null) {

                    Image(
                        painter = painterResource(imageId),
                        contentDescription = "Фото",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(8.dp))
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.outline,
                                RoundedCornerShape(8.dp)
                            )
                    )

                } else {


                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("ФОТО")
                    }
                }

                Surface(
                    modifier = Modifier.align(Alignment.BottomEnd),
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(5.dp)
                ) {

                    Text(
                        text = "БР ${rating.ifBlank { "—" }}",
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(5.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = name.ifBlank { "Название" },
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = description.ifBlank { "Описание" },
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}


@Composable
fun TankStatsSection(
    firepower: Int,
    armor: Int,
    mobility: Int,
    totalPoints: Int,
    onFirepowerChange: (Int) -> Unit,
    onArmorChange: (Int) -> Unit,
    onMobilityChange: (Int) -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = "ХАРАКТЕРИСТИКИ",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Очки: $totalPoints / 15",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))

            StatRow("Пробитие", firepower, totalPoints, onFirepowerChange)

            StatRow("Броня", armor, totalPoints, onArmorChange)

            StatRow("Подвижность", mobility, totalPoints, onMobilityChange)
        }
    }
}


@Composable
private fun StatRow(
    name: String,
    value: Int,
    totalPoints: Int,
    onChange: (Int) -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = name,
            modifier = Modifier.weight(1f)
        )

        Text("$value / 10")

        TextButton(
            onClick = { onChange(value - 1) },
            enabled = value > 0
        ) {
            Text("−")
        }

        TextButton(
            onClick = { onChange(value + 1) },
            enabled = value < 10 && totalPoints < 15
        ) {
            Text("+")
        }
    }
}



@Composable
fun InventoryRow(
    item: String,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = item,
            modifier = Modifier.weight(1f)
        )

        TextButton(onClick = onDelete) {
            Text("-")
        }
    }
}