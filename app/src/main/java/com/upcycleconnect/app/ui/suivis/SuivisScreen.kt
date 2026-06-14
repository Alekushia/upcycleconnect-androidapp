package com.upcycleconnect.app.ui.suivis

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.upcycleconnect.app.data.api.Constants
import com.upcycleconnect.app.data.model.PurchaseDto
import com.upcycleconnect.app.ui.components.EmptyState
import com.upcycleconnect.app.ui.components.ErrorBox
import com.upcycleconnect.app.ui.components.LoadingBox
import com.upcycleconnect.app.ui.components.StatusBadge
import com.upcycleconnect.app.ui.components.border
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary

@Composable
fun SuivisScreen(
    onPurchaseClick: (Int) -> Unit,
    viewModel: SuivisViewModel = hiltViewModel()
) {
    val content by viewModel.content.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        Text(
            text = "Mes suivis",
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            modifier = Modifier.padding(16.dp)
        )

        when (val c = content) {
            SuivisContent.Loading -> LoadingBox()
            SuivisContent.Empty -> EmptyState(
                icon = Icons.Outlined.LocalShipping,
                message = "Aucun suivi pour le moment"
            )
            is SuivisContent.Error -> ErrorBox(message = c.message, onRetry = viewModel::load)
            is SuivisContent.Content -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(c.items, key = { it.id }) { purchase ->
                    PurchaseCard(purchase) { onPurchaseClick(purchase.id) }
                }
            }
        }
    }
}

@Composable
private fun PurchaseCard(purchase: PurchaseDto, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .border(BorderColor)
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = Constants.resolveImageUrl(purchase.deposit.photo1),
            contentDescription = purchase.deposit.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(72.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(BackgroundColor)
        )
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = purchase.deposit.title,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            purchase.deposit.collection_point?.let {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = it.name,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
            }
            Spacer(Modifier.height(8.dp))
            StatusBadge(status = purchase.status)
        }
    }
}
