package com.example.proy_api_star_wars.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SimpleItemCard(title: String, subtitle: String? = null, onClick: () -> Unit = {}) {
    Card(modifier = Modifier
        .padding(8.dp)
        .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = title)
            if (!subtitle.isNullOrBlank()) Text(text = subtitle)
        }
    }
}