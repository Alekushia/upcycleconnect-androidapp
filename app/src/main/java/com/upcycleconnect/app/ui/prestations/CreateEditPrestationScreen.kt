package com.upcycleconnect.app.ui.prestations

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.upcycleconnect.app.ui.components.SectionHeader
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleSecondaryButton
import com.upcycleconnect.app.ui.components.UpcycleTextField
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary
import com.upcycleconnect.app.ui.theme.TextSecondary

private data class PriceTypeOption(val value: String, val label: String)

private val priceTypeOptions = listOf(
    PriceTypeOption("fixed", "Fixe"),
    PriceTypeOption("hourly", "À l'heure"),
    PriceTypeOption("quote", "Sur devis")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateEditPrestationScreen(
    prestationId: Int?,
    onBack: () -> Unit,
    viewModel: CreateEditPrestationViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(prestationId) { viewModel.init(prestationId) }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is CreateEditEvent.Saved -> {
                    snackbarHostState.showSnackbar(event.message)
                    onBack()
                }
                is CreateEditEvent.Message -> snackbarHostState.showSnackbar(event.message)
            }
        }
    }

    Scaffold(
        containerColor = BackgroundColor,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text(if (state.isEdit) "Modifier la prestation" else "Nouvelle prestation") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour",
                            tint = TextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SurfaceColor,
                    titleContentColor = TextPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            UpcycleTextField(
                value = state.title,
                onValueChange = viewModel::onTitleChange,
                label = "Titre"
            )

            Spacer(Modifier.height(14.dp))
            CategoryDropdown(
                categories = state.categories,
                selectedId = state.categoryId,
                onSelected = viewModel::onCategoryChange
            )

            Spacer(Modifier.height(14.dp))
            UpcycleTextField(
                value = state.description,
                onValueChange = viewModel::onDescriptionChange,
                label = "Description",
                singleLine = false,
                minLines = 4
            )

            Spacer(Modifier.height(14.dp))
            UpcycleTextField(
                value = state.location,
                onValueChange = viewModel::onLocationChange,
                label = "Lieu / Adresse",
                placeholder = "Sera ajouté à la description"
            )

            Spacer(Modifier.height(14.dp))
            UpcycleTextField(
                value = state.price,
                onValueChange = viewModel::onPriceChange,
                label = "Prix (optionnel)",
                keyboardType = KeyboardType.Decimal,
                supportingText = if (state.priceType == "quote") "Non requis pour un tarif sur devis" else null
            )

            Spacer(Modifier.height(16.dp))
            SectionHeader("Type de prix")
            priceTypeOptions.forEach { option ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = state.priceType == option.value,
                            onClick = { viewModel.onPriceTypeChange(option.value) }
                        )
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = state.priceType == option.value,
                        onClick = { viewModel.onPriceTypeChange(option.value) }
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(option.label, color = TextSecondary, style = MaterialTheme.typography.bodyLarge)
                }
            }

            if (state.error != null) {
                Spacer(Modifier.height(8.dp))
                Text(state.error!!, color = StatusRefused, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(Modifier.height(24.dp))
            UpcycleButton(
                text = "Enregistrer en brouillon",
                onClick = viewModel::saveDraft,
                loading = state.saving
            )

            if (state.canSubmit) {
                Spacer(Modifier.height(12.dp))
                UpcycleSecondaryButton(
                    text = "Soumettre pour validation",
                    onClick = viewModel::submit,
                    enabled = !state.saving
                )
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CategoryDropdown(
    categories: List<com.upcycleconnect.app.data.model.CategoryDto>,
    selectedId: Int?,
    onSelected: (Int?) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedName = categories.firstOrNull { it.id == selectedId }?.name ?: "Sélectionner une catégorie"

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = selectedName,
            onValueChange = {},
            readOnly = true,
            label = { Text("Catégorie") },
            trailingIcon = {
                Icon(Icons.Filled.ArrowDropDown, contentDescription = null, tint = TextMuted)
            },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = SurfaceColor,
                unfocusedContainerColor = SurfaceColor,
                focusedIndicatorColor = Primary,
                unfocusedIndicatorColor = BorderColor,
                focusedLabelColor = Primary,
                unfocusedLabelColor = TextMuted
            )
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            categories.forEach { category ->
                DropdownMenuItem(
                    text = { Text(category.name, color = TextPrimary) },
                    onClick = {
                        onSelected(category.id)
                        expanded = false
                    }
                )
            }
        }
    }
}
