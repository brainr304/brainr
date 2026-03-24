package com.example.studrutskiy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studrutskiy.ui.theme.*

@Composable
fun CanteenLight(
    onBack: () -> Unit,
    onThemeToggle: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            MainHeaderButton(
                icon = Icons.Default.ArrowBack,
                onClick = onBack,
                modifier = Modifier.align(Alignment.CenterStart)
            )

            Row(
                modifier = Modifier.align(Alignment.Center),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.RestaurantMenu,
                    contentDescription = null,
                    tint = Color(0xFF1E56DE),
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = "Меню столовой",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B)
                    )
                )
            }

            MainHeaderButton(
                icon = Icons.Default.Brightness2,
                onClick = onThemeToggle,
                modifier = Modifier.align(Alignment.CenterEnd),
                iconModifier = Modifier.graphicsLayer(scaleX = -1f)
            )
        }

        // Day Selector
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .shadow(elevation = 16.dp, shape = RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val days = listOf("По", "Вт", "Ср", "Че", "Пя", "Су", "Во")
                days.forEach { day ->
                    DayItem(day = day, isSelected = day == "Су")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Breakfast Section
        MenuSection(
            title = "Завтрак",
            dishes = listOf(
                DishItemData("Оладьи", "Со сметаной и медом", "60₽"),
                DishItemData("Колбаса жареная", "С яйцом", "70₽"),
                DishItemData("Кофе", "Капучино", "40₽")
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Lunch Section
        MenuSection(
            title = "Обед",
            dishes = listOf(
                DishItemData("Уха", "Из речной рыбы", "90₽"),
                DishItemData("Отбивная", "С картофелем фри", "135₽"),
                DishItemData("Салат свежий", "Помидоры, огурцы, перец", "60₽"),
                DishItemData("Морс", "Брусничный", "25₽")
            )
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Меню может изменяться. Актуальную информацию уточняйте в столовой",
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 40.dp),
            textAlign = TextAlign.Center,
            color = Color.Gray,
            fontSize = 12.sp
        )
    }
}

@Composable
fun DayItem(day: String, isSelected: Boolean) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) Color(0xFF1E56DE) else Color(0xFFF1F5F9))
            .clickable { /* Handle Day Click */ },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = day,
            color = if (isSelected) Color.White else Color(0xFF64748B),
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
        if (isSelected) {
            // Shadow under selected day to match mockup
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .shadow(elevation = 8.dp, shape = RoundedCornerShape(12.dp))
            )
        }
    }
}

@Composable
fun MenuSection(title: String, dishes: List<DishItemData>) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .shadow(elevation = 16.dp, shape = RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B)
                ),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                dishes.forEach { dish ->
                    DishCard(dish)
                }
            }
        }
    }
}

@Composable
fun DishCard(dish: DishItemData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEFF6FF))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = dish.name,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B),
                    fontSize = 15.sp
                )
                Text(
                    text = dish.description,
                    color = Color(0xFF64748B),
                    fontSize = 12.sp
                )
            }
            Text(
                text = dish.price,
                color = Color(0xFF3B82F6),
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }
    }
}

data class DishItemData(
    val name: String,
    val description: String,
    val price: String
)

@Composable
private fun MainHeaderButton(
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconModifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .shadow(4.dp, CircleShape)
            .background(Color.White, CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF1E56DE),
            modifier = iconModifier.size(24.dp)
        )
    }
}
