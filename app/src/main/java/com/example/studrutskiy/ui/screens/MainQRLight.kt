package com.example.studrutskiy.ui.screens

import androidx.compose.foundation.Canvas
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import android.net.Uri
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import com.example.studrutskiy.util.AvatarStorage
import com.example.studrutskiy.util.UserPreferences
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studrutskiy.ui.theme.*

@Composable
fun MainQRLight(
    onAvatarClick: () -> Unit,
    onThemeToggle: () -> Unit,
    onCanteenClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    val context = LocalContext.current
    var avatarUri by remember { mutableStateOf(AvatarStorage.getAvatarUri(context)) }
    
    val firstname = UserPreferences.getFirstname(context) ?: "Имя"
    val lastname = UserPreferences.getLastname(context) ?: "Фамилия"
    val collegeId = UserPreferences.getCollegeId(context) ?: "pec"
    val studentId = UserPreferences.getStudentId(context) ?: "Нет ID"
    val apiAvatarUrl = UserPreferences.getAvatarUrl(context)

    LaunchedEffect(Unit) {
        avatarUri = AvatarStorage.getAvatarUri(context)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp)
    ) {
        // Header Buttons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MainHeaderButton(icon = Icons.Default.Person, onClick = onAvatarClick)

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MainHeaderButton(
                    icon = Icons.Default.Brightness2,
                    onClick = onThemeToggle,
                    iconModifier = Modifier.graphicsLayer(scaleX = -1f)
                )
                MainHeaderButton(
                    icon = Icons.Default.Logout, 
                    onClick = {
                        UserPreferences.clearUser(context)
                        onLogoutClick()
                    }
                )
            }
        }

        // Main Student Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .shadow(elevation = 16.dp, shape = RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Blue Header in Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(Color(0xFF3B82F6), Color(0xFF1D4ED8))
                            )
                        ),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Column(
                        modifier = Modifier.padding(top = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Студенческий билет",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "ПЭК ГГТУ",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 14.sp
                        )
                    }
                }
                
                // Adjusted positioning to not cover the header text
                Spacer(modifier = Modifier.height(24.dp))
                
                // Avatar
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .border(4.dp, Color(0xFF3B82F6), CircleShape)
                        .padding(4.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                    val imageToLoad = avatarUri ?: apiAvatarUrl
                    if (imageToLoad != null) {
                        AsyncImage(
                            model = imageToLoad,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize().clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize().padding(16.dp),
                            tint = Color(0xFF3B82F6) // Light blue tint to match border
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Name
                Text(
                    text = "$firstname $lastname",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B)
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Info Sections
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    MainInfoSection(
                        title = "Специальность",
                        value = "09.02.07. Информационные системы и программирование"
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    MainInfoSection(title = "Курс", value = "3")
                    Spacer(modifier = Modifier.height(24.dp))

                    // QR Code Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = QrBgGray)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "QR-код студента",
                                color = Color.Gray,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )

                            // QR - centered
                            Box(
                                modifier = Modifier
                                    .size(180.dp)
                                    .background(Color.White)
                                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                val qrJson = """{"college_id":"$collegeId","student_id":"$studentId"}"""
                                RealQrCode(
                                    content = qrJson,
                                    color = Color(0xFF3B82F6),
                                    modifier = Modifier.fillMaxSize().padding(12.dp)
                                )
                            }

                            Text(
                                text = "ID: $studentId",
                                color = Color.Gray,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(top = 12.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Canteen Button
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .clickable { onCanteenClick() }
                .shadow(elevation = 8.dp, shape = RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(0xFF1E56DE), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Restaurant,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp)
                ) {
                    Text(
                        text = "Меню столовой",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = "Расписание питания",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = Color.LightGray
                )
            }
        }
    }
}

@Composable
fun MainHeaderButton(
    icon: ImageVector,
    onClick: () -> Unit,
    iconModifier: Modifier = Modifier
) {
    Box(
        modifier = Modifier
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

@Composable
fun MainInfoSection(title: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SpecialtyCardBg)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = title,
                color = SpecialtyTitleBlue,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, color = Color.Black, fontSize = 14.sp)
        }
    }
}
