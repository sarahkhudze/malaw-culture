package com.example.malawi_culture.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.malawi_culture.data.model.CultureItem
import com.example.malawi_culture.ui.theme.Purple50
import kotlinx.coroutines.delay

@Composable
fun CultureCard(
    cultureItem: CultureItem,
    modifier: Modifier = Modifier
) {
    var isPressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.02f else 1f,
        animationSpec = tween(200),
        label = "scale"
    )

    var currentImageIndex by remember { mutableStateOf(0) }

    // Auto-slide images safely
    LaunchedEffect(cultureItem.imageResList) {
        if (cultureItem.imageResList.size > 1) {
            while (true) {
                delay(4000)
                currentImageIndex =
                    (currentImageIndex + 1) % cultureItem.imageResList.size
            }
        }
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .scale(scale)
            .padding(16.dp),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {

            // ✅ SAFE image rendering
            if (cultureItem.imageResList.isNotEmpty()) {
                Image(
                    painter = painterResource(
                        id = cultureItem.imageResList[currentImageIndex]
                    ),
                    contentDescription = cultureItem.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(
                            RoundedCornerShape(
                                topStart = 14.dp,
                                topEnd = 14.dp
                            )
                        )
                        .clickable {
                            currentImageIndex =
                                (currentImageIndex + 1) %
                                        cultureItem.imageResList.size
                        }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = cultureItem.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Purple50,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = cultureItem.description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                )
            )
        }
    }
}
