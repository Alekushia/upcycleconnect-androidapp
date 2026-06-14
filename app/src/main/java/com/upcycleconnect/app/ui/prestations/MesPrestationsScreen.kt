package com.upcycleconnect.app.ui.prestations

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.upcycleconnect.app.data.model.PrestationDto
import com.upcycleconnect.app.ui.components.EmptyState
import com.upcycleconnect.app.ui.components.ErrorBox
import com.upcycleconnect.app.ui.components.LoadingBox
import com.upcycleconnect.app.ui.components.StatusBadge
import com.upcycleconnect.app.ui.components.TagChip
import com.upcycleconnect.app.ui.components.border
import com.upcycleconnect.app.ui.components.categoryColor
import com.upcycleconnect.app.ui.prestations.util.formatPrice
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextPrimary
import com.upcycleconnect.app.ui.theme.TextSecondary

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MesPrestationsScreen(
    onCreate: () -> Unit,
    onPrestationClick: (Int) -> Unit,
    onEditDraft: (Int) -> Unit = onPrestationClick,
    viewModel: PrestationsViewModel = hiltViewModel()
) {
    val content by viewModel.content.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    var deleteTarget by remember { mutableStateOf<PrestationDto?>(null) }
    var selectedTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        viewModel.messages.collect { snackbarHostState.showSnackbar(it) }
    }

    Box(modifier = Modifier.fillMaxSize().background(BackgroundColor)) {
        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "Mes prestations",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
                modifier = Modifier.padding(16.dp)
            )

            when (val c = content) {
                PrestationsContent.Loading -> LoadingBox()
                PrestationsContent.Empty -> {
                    TabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = BackgroundColor,
                        contentColor = Primary
                    ) {
                        Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Publiées") })
                        Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Brouillons") })
                    }
                    EmptyState(
                        icon = Icons.Outlined.WorkOutline,
                        message = "Vous n'avez pas encore de prestation.\nAppuyez sur + pour en créer une."
                    )
                }
                is PrestationsContent.Error -> ErrorBox(message = c.message, onRetry = viewModel::load)
                is PrestationsContent.Content -> {
                    TabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = BackgroundColor,
                        contentColor = Primary
                    ) {
                        Tab(
                            selected = selectedTab == 0,
                            onClick = { selectedTab = 0 },
                            text = {
                                val count = c.published.size
                                Text(if (count > 0) "Publiées ($count)" else "Publiées")
                            }
                        )
                        Tab(
                            selected = selectedTab == 1,
                            onClick = { selectedTab = 1 },
                            text = {
                                val count = c.drafts.size
                                Text(if (count > 0) "Brouillons ($count)" else "Brouillons")
                            }
                        )
                    }

                    val items = if (selectedTab == 0) c.published else c.drafts
                    val emptyMessage = if (selectedTab == 0)
                        "Aucune prestation publiée."
                    else
                        "Aucun brouillon.\nAppuyez sur + pour créer une prestation."

                    if (items.isEmpty()) {
                        EmptyState(
                            icon = if (selectedTab == 1) Icons.Outlined.EditNote else Icons.Outlined.WorkOutline,
                            message = emptyMessage
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 88.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(items, key = { it.id }) { prestation ->
                                PrestationCard(
                                    prestation = prestation,
                                    onClick = {
                                        if (selectedTab == 1) onEditDraft(prestation.id)
                                        else onPrestationClick(prestation.id)
                                    },
                                    onLongPress = { deleteTarget = prestation }
                                )
                            }
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = onCreate,
            containerColor = Primary,
            contentColor = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Créer une prestation")
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }

    deleteTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            containerColor = SurfaceColor,
            title = { Text("Supprimer la prestation", color = TextPrimary) },
            text = {
                Text(
                    "Voulez-vous vraiment supprimer « ${target.title} » ? Cette action est irréversible.",
                    color = TextSecondary
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.delete(target.id)
                    deleteTarget = null
                }) {
                    Text("Supprimer", color = StatusRefused, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { deleteTarget = null }) {
                    Text("Annuler", color = TextSecondary)
                }
            }
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun PrestationCard(
    prestation: PrestationDto,
    onClick: () -> Unit,
    onLongPress: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .border(BorderColor)
            .combinedClickable(onClick = onClick, onLongClick = onLongPress)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = prestation.title,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.height(4.dp))
            StatusBadge(status = prestation.status)
        }
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            prestation.category?.let {
                TagChip(text = it.name, color = categoryColor(it.color))
            } ?: Box(Modifier)
            Text(
                text = formatPrice(prestation.price, prestation.price_type),
                style = MaterialTheme.typography.titleMedium,
                color = Primary,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
