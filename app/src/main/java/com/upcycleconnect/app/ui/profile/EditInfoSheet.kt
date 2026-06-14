package com.upcycleconnect.app.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.upcycleconnect.app.data.model.UserDto
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleTextField
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditInfoSheet(
    user: UserDto?,
    saving: Boolean,
    onDismiss: () -> Unit,
    onSave: (firstName: String, lastName: String, phone: String?) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var firstName by remember { mutableStateOf(user?.first_name.orEmpty()) }
    var lastName by remember { mutableStateOf(user?.last_name.orEmpty()) }
    var phone by remember { mutableStateOf(user?.phone.orEmpty()) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = SurfaceColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                "Informations personnelles",
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )
            UpcycleTextField(value = firstName, onValueChange = { firstName = it }, label = "Prénom")
            UpcycleTextField(value = lastName, onValueChange = { lastName = it }, label = "Nom")
            UpcycleTextField(
                value = phone,
                onValueChange = { phone = it },
                label = "Téléphone",
                keyboardType = KeyboardType.Phone
            )
            Spacer(Modifier.height(4.dp))
            UpcycleButton(
                text = "Enregistrer",
                loading = saving,
                enabled = firstName.isNotBlank() && lastName.isNotBlank(),
                onClick = { onSave(firstName.trim(), lastName.trim(), phone.trim().takeIf { it.isNotEmpty() }) }
            )
        }
    }
}
