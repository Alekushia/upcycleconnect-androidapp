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
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleTextField
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangeEmailSheet(
    saving: Boolean,
    onDismiss: () -> Unit,
    onSave: (newEmail: String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var newEmail by remember { mutableStateOf("") }

    val valid = android.util.Patterns.EMAIL_ADDRESS.matcher(newEmail.trim()).matches()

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
                "Changer l'adresse email",
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )
            Text(
                "Un email de vérification sera envoyé à votre adresse actuelle pour confirmer le changement.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
            UpcycleTextField(
                value = newEmail,
                onValueChange = { newEmail = it },
                label = "Nouvel email",
                keyboardType = KeyboardType.Email,
                isError = newEmail.isNotBlank() && !valid
            )
            Spacer(Modifier.height(4.dp))
            UpcycleButton(
                text = "Envoyer la vérification",
                loading = saving,
                enabled = valid,
                onClick = { onSave(newEmail.trim()) }
            )
        }
    }
}
