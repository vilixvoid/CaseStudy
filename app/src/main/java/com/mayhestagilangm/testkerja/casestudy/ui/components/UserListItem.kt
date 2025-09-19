package com.mayhestagilangm.testkerja.casestudy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mayhestagilangm.testkerja.casestudy.domain.model.User


@Composable
fun UserListItem(
    user: User,
    isLandscape: Boolean,
    onClick: () -> Unit
) {
    val bgColor = if (isLandscape) {
        when {
            user.age <= 30 -> Color(0xFFB8E986)   // hijau
            user.age in 31..40 -> Color(0xFFFFF59D) // kuning
            else -> Color(0xFFFFCC80)            // oren
        }
    } else {
        Color.White
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() }
            .background(bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("${user.firstName} ${user.lastName}", fontWeight = FontWeight.Bold)
                Text("Age: ${user.age}")
                Text(user.email)
            }
        }
    }
}
