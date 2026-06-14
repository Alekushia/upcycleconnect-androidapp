package com.upcycleconnect.app.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.upcycleconnect.app.data.model.ProviderProfileDto
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleTextField
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditCompanySheet(
    company: ProviderProfileDto?,
    saving: Boolean,
    onDismiss: () -> Unit,
    onSave: (companyName: String, description: String?, website: String?) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var companyName by remember { mutableStateOf(company?.company_name.orEmpty()) }
    var description by remember { mutableStateOf(company?.description.orEmpty()) }
    var website by remember { mutableStateOf(company?.website.orEmpty()) }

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
                "Informations entreprise",
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )
            UpcycleTextField(
                value = companyName,
                onValueChange = { companyName = it },
                label = "Nom de l'entreprise"
            )
            UpcycleTextField(
                value = description,
                onValueChange = { description = it },
                label = "Description",
                singleLine = false,
                minLines = 3
            )
            UpcycleTextField(
                value = website,
                onValueChange = { website = it },
                label = "Site web",
                keyboardType = KeyboardType.Uri
            )
            Spacer(Modifier.height(4.dp))
            UpcycleButton(
                text = "Enregistrer",
                loading = saving,
                enabled = companyName.isNotBlank(),
                onClick = {
                    onSave(
                        companyName.trim(),
                        description.trim().takeIf { it.isNotEmpty() },
                        website.trim().takeIf { it.isNotEmpty() }
                    )
                }
            )
        }
    }
}
