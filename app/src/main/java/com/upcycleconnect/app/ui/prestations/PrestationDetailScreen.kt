package com.upcycleconnect.app.ui.prestations

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.upcycleconnect.app.data.api.Constants
import com.upcycleconnect.app.data.model.ParticipantDto
import com.upcycleconnect.app.data.model.PrestationDto
import com.upcycleconnect.app.ui.components.ErrorBox
import com.upcycleconnect.app.ui.components.LoadingBox
import com.upcycleconnect.app.ui.components.StatusBadge
import com.upcycleconnect.app.ui.components.TagChip
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleSecondaryButton
import com.upcycleconnect.app.ui.components.border
import com.upcycleconnect.app.ui.components.categoryColor
import com.upcycleconnect.app.ui.prestations.util.formatPrice
import com.upcycleconnect.app.ui.prestations.util.priceTypeLabel
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary
import com.upcycleconnect.app.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrestationDetailScreen(
    prestationId: Int,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
    viewModel: PrestationDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    var contractSheetVisible by remember { mutableStateOf(false) }

    LaunchedEffect(prestationId) { viewModel.load(prestationId) }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is PrestationDetailEvent.Message -> snackbarHostState.showSnackbar(event.message)
                PrestationDetailEvent.ContractSent -> {
                    contractSheetVisible = false
                    snackbarHostState.showSnackbar("Contrat envoyé aux participants")
                }
                PrestationDetailEvent.Refreshed -> Unit
            }
        }
    }

    Scaffold(
        containerColor = BackgroundColor,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            androidx.compose.material3.TopAppBar(
                title = { Text("Détail prestation") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour",
                            tint = TextPrimary
                        )
                    }
                },
                actions = {
                    if (state.prestation != null) {
                        IconButton(onClick = { onEdit(prestationId) }) {
                            Icon(Icons.Filled.Edit, contentDescription = "Modifier", tint = Primary)
                        }
                    }
                },
                colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                    containerColor = SurfaceColor,
                    titleContentColor = TextPrimary
                )
            )
        }
    ) { padding ->
        when {
            state.loading -> LoadingBox(modifier = Modifier.padding(padding))
            state.error != null -> ErrorBox(
                message = state.error!!,
                modifier = Modifier.padding(padding),
                onRetry = { viewModel.load(prestationId) }
            )
            state.prestation != null -> DetailContent(
                prestation = state.prestation!!,
                participants = state.participants,
                submitting = state.submitting,
                onSubmit = viewModel::submit,
                onOpenContract = { contractSheetVisible = true },
                onEdit = { onEdit(prestationId) },
                modifier = Modifier.padding(padding)
            )
        }
    }

    if (contractSheetVisible) {
        ContractSheet(
            sending = state.sendingContract,
            onDismiss = { contractSheetVisible = false },
            onSend = viewModel::sendContract
        )
    }
}

@Composable
private fun DetailContent(
    prestation: PrestationDto,
    participants: List<ParticipantDto>,
    submitting: Boolean,
    onSubmit: () -> Unit,
    onOpenContract: () -> Unit,
    onEdit: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = prestation.title,
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            StatusBadge(status = prestation.status)
        }

        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            prestation.category?.let {
                TagChip(text = it.name, color = categoryColor(it.color))
                Spacer(Modifier.width(8.dp))
            }
            Text(
                text = formatPrice(prestation.price, prestation.price_type),
                style = MaterialTheme.typography.titleMedium,
                color = Primary,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(Modifier.height(2.dp))
        Text(
            text = priceTypeLabel(prestation.price_type),
            style = MaterialTheme.typography.bodySmall,
            color = TextMuted
        )

        if (!prestation.description.isNullOrBlank()) {
            Spacer(Modifier.height(16.dp))
            Text(
                text = prestation.description,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )
        }

        Spacer(Modifier.height(24.dp))
        UpcycleSecondaryButton(text = "Modifier", onClick = { onEdit(prestation.id) })

        if (prestation.status.equals("draft", ignoreCase = true)) {
            Spacer(Modifier.height(12.dp))
            UpcycleButton(
                text = "Soumettre pour validation",
                onClick = onSubmit,
                loading = submitting
            )
        }

        Spacer(Modifier.height(28.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Participants inscrits",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Spacer(Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Primary)
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Text(
                    text = participants.size.toString(),
                    style = MaterialTheme.typography.labelMedium,
                    color = SurfaceColor,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(12.dp))
        if (participants.isEmpty()) {
            Text(
                text = "0 participant",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
        } else {
            
            participants.forEach { participant ->
                ParticipantRow(participant)
                Spacer(Modifier.height(8.dp))
            }
        }

        Spacer(Modifier.height(20.dp))
        UpcycleButton(
            text = "Envoyer le contrat de prestation",
            onClick = onOpenContract
        )
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun ParticipantRow(participant: ParticipantDto) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .border(BorderColor)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (!participant.avatar_url.isNullOrBlank()) {
            AsyncImage(
                model = Constants.resolveImageUrl(participant.avatar_url),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(BackgroundColor)
            )
        } else {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Outlined.Person, contentDescription = null, tint = Primary)
            }
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "${participant.first_name} ${participant.last_name}".trim(),
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Text(
                text = participant.email,
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted
            )
            Text(
                text = "Inscrit le ${formatIsoDate(participant.registered_at)}",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}

private fun formatIsoDate(iso: String): String {
    return try {
        val datePart = iso.substringBefore('T')
        val parts = datePart.split("-")
        if (parts.size == 3) "${parts[2]}/${parts[1]}/${parts[0]}" else iso
    } catch (e: Exception) {
        iso
    }
}
