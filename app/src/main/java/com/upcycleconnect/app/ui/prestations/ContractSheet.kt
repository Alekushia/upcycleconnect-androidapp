package com.upcycleconnect.app.ui.prestations

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.upcycleconnect.app.data.model.ContractRequest
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleTextField
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContractSheet(
    sending: Boolean,
    onDismiss: () -> Unit,
    onSend: (ContractRequest) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    var rules by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var selectedDateMillis by remember { mutableStateOf<Long?>(null) }
    var selectedHour by remember { mutableStateOf<Int?>(null) }
    var selectedMinute by remember { mutableStateOf<Int?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = SurfaceColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Contrat de prestation",
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )

            UpcycleTextField(
                value = rules,
                onValueChange = { rules = it; error = null },
                label = "Règlement",
                placeholder = "Rédigez les règles à respecter lors de cette prestation...",
                singleLine = false,
                minLines = 3
            )

            UpcycleTextField(
                value = description,
                onValueChange = { description = it; error = null },
                label = "Déroulement",
                placeholder = "Décrivez comment va se dérouler la prestation...",
                singleLine = false,
                minLines = 3
            )

            UpcycleTextField(
                value = location,
                onValueChange = { location = it; error = null },
                label = "Lieu",
                placeholder = "Adresse complète"
            )

            PickerField(
                label = "Date",
                value = selectedDateMillis?.let { formatDate(it) } ?: "Sélectionner une date",
                icon = { Icon(Icons.Outlined.CalendarMonth, contentDescription = null, tint = TextMuted) },
                onClick = { showDatePicker = true }
            )

            PickerField(
                label = "Heure",
                value = if (selectedHour != null && selectedMinute != null) {
                    String.format(Locale.FRANCE, "%02d:%02d", selectedHour, selectedMinute)
                } else {
                    "Sélectionner une heure"
                },
                icon = { Icon(Icons.Outlined.Schedule, contentDescription = null, tint = TextMuted) },
                onClick = { showTimePicker = true }
            )

            if (error != null) {
                Text(error!!, color = StatusRefused, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(Modifier.height(4.dp))
            UpcycleButton(
                text = "Envoyer à tous les participants",
                loading = sending,
                onClick = {
                    val validation = validate(rules, description, location, selectedDateMillis, selectedHour, selectedMinute)
                    if (validation != null) {
                        error = validation
                        return@UpcycleButton
                    }
                    val scheduledAt = buildIso8601(
                        selectedDateMillis!!,
                        selectedHour!!,
                        selectedMinute!!
                    )
                    onSend(
                        ContractRequest(
                            rules = rules.trim(),
                            description = description.trim(),
                            location = location.trim(),
                            scheduled_at = scheduledAt
                        )
                    )
                }
            )
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = selectedDateMillis)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedDateMillis = datePickerState.selectedDateMillis
                    showDatePicker = false
                }) { Text("OK", color = Primary, fontWeight = FontWeight.SemiBold) }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("Annuler", color = TextMuted)
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        val timeState = rememberTimePickerState(
            initialHour = selectedHour ?: 9,
            initialMinute = selectedMinute ?: 0,
            is24Hour = true
        )
        DatePickerDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    selectedHour = timeState.hour
                    selectedMinute = timeState.minute
                    showTimePicker = false
                }) { Text("OK", color = Primary, fontWeight = FontWeight.SemiBold) }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Annuler", color = TextMuted)
                }
            }
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TimePicker(state = timeState)
            }
        }
    }
}

@Composable
private fun PickerField(
    label: String,
    value: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = TextMuted)
        Spacer(Modifier.height(4.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(value, color = TextPrimary, style = MaterialTheme.typography.bodyLarge)
            icon()
        }
        androidx.compose.material3.HorizontalDivider(color = BorderColor)
    }
}

private fun validate(
    rules: String,
    description: String,
    location: String,
    dateMillis: Long?,
    hour: Int?,
    minute: Int?
): String? {
    if (rules.isBlank()) return "Le règlement est obligatoire."
    if (description.isBlank()) return "Le déroulement est obligatoire."
    if (location.isBlank()) return "Le lieu est obligatoire."
    if (dateMillis == null) return "Veuillez choisir une date."
    if (hour == null || minute == null) return "Veuillez choisir une heure."
    return null
}

private fun formatDate(millis: Long): String {
    val cal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply { timeInMillis = millis }
    return String.format(
        Locale.FRANCE,
        "%02d/%02d/%04d",
        cal.get(Calendar.DAY_OF_MONTH),
        cal.get(Calendar.MONTH) + 1,
        cal.get(Calendar.YEAR)
    )
}

private fun buildIso8601(dateMillis: Long, hour: Int, minute: Int): String {
    val utc = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply { timeInMillis = dateMillis }
    val local = Calendar.getInstance().apply {
        set(Calendar.YEAR, utc.get(Calendar.YEAR))
        set(Calendar.MONTH, utc.get(Calendar.MONTH))
        set(Calendar.DAY_OF_MONTH, utc.get(Calendar.DAY_OF_MONTH))
        set(Calendar.HOUR_OF_DAY, hour)
        set(Calendar.MINUTE, minute)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }
    val formatter = java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US)
    return formatter.format(local.time)
}
