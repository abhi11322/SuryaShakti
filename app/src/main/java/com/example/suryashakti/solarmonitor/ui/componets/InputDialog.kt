package com.suryashakti.solarmonitor.ui.componets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.SolarPower
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Composable
fun InputDialog(
    isSaving: Boolean,
    onDismiss: () -> Unit,
    onSave: (generation: Double, consumption: Double, unitRate: Double) -> Unit
) {
    val focusManager = LocalFocusManager.current

    var generationText  by remember { mutableStateOf("") }
    var consumptionText by remember { mutableStateOf("") }
    var unitRateText    by remember { mutableStateOf("") }

    var genError  by remember { mutableStateOf<String?>(null) }
    var conError  by remember { mutableStateOf<String?>(null) }
    var rateError by remember { mutableStateOf<String?>(null) }

    fun validate(): Boolean {
        var valid = true

        val gen = generationText.toDoubleOrNull()
        if (gen == null || gen < 0) {
            genError = "Enter a valid non-negative number"
            valid = false
        } else genError = null

        val con = consumptionText.toDoubleOrNull()
        if (con == null || con < 0) {
            conError = "Enter a valid non-negative number"
            valid = false
        } else conError = null

        val rate = unitRateText.toDoubleOrNull()
        if (rate == null || rate <= 0) {
            rateError = "Enter a positive unit rate"
            valid = false
        } else rateError = null

        return valid
    }

    Dialog(onDismissRequest = { if (!isSaving) onDismiss() }) {
        Card(
            shape    = MaterialTheme.shapes.large,
            colors   = CardDefaults.cardColors(
                containerColor = Color(0xFF1A1A1A)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text  = "Add Energy Data",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text  = "Enter today's solar and grid figures",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(4.dp))

                OutlinedTextField(
                    value       = generationText,
                    onValueChange = {
                        generationText = it
                        genError = null
                    },
                    label       = { Text("Solar Generation (kWh)") },
                    leadingIcon = {
                        Icon(
                            Icons.Filled.SolarPower,
                            contentDescription = null,
                            tint = Color(0xFFFFB300)
                        )
                    },
                    supportingText = genError?.let { { Text(it) } },
                    isError        = genError != null,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction    = ImeAction.Next
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = { focusManager.moveFocus(FocusDirection.Down) }
                    ),
                    singleLine = true,
                    modifier   = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value       = consumptionText,
                    onValueChange = {
                        consumptionText = it
                        conError = null
                    },
                    label       = { Text("Electricity Consumption (kWh)") },
                    leadingIcon = {
                        Icon(
                            Icons.Filled.Bolt,
                            contentDescription = null,
                            tint = Color(0xFFFFB300)
                        )
                    },
                    supportingText = conError?.let { { Text(it) } },
                    isError        = conError != null,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction    = ImeAction.Next
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = { focusManager.moveFocus(FocusDirection.Down) }
                    ),
                    singleLine = true,
                    modifier   = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value       = unitRateText,
                    onValueChange = {
                        unitRateText = it
                        rateError = null
                    },
                    label       = { Text("Unit Rate (₹ / kWh)") },
                    leadingIcon = {
                        Icon(
                            Icons.Filled.CurrencyRupee,
                            contentDescription = null,
                            tint = Color(0xFFFFB300)
                        )
                    },
                    supportingText = rateError?.let { { Text(it) } },
                    isError        = rateError != null,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction    = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            focusManager.clearFocus()
                            if (validate()) {
                                onSave(
                                    generationText.toDouble(),
                                    consumptionText.toDouble(),
                                    unitRateText.toDouble()
                                )
                            }
                        }
                    ),
                    singleLine = true,
                    modifier   = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick  = { if (!isSaving) onDismiss() },
                        enabled  = !isSaving
                    ) {
                        Text("Cancel")
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Button(
                        onClick = {
                            focusManager.clearFocus()
                            if (validate()) {
                                onSave(
                                    generationText.toDouble(),
                                    consumptionText.toDouble(),
                                    unitRateText.toDouble()
                                )
                            }
                        },
                        enabled = !isSaving,
                        colors  = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFFB300)
                        )
                    ) {
                        if (isSaving) {
                            CircularProgressIndicator(
                                strokeWidth = 2.dp,
                                color       = Color.Black,
                                modifier    = Modifier
                                    .width(18.dp)
                                    .height(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                        Text(
                            text = if (isSaving) "Saving…" else "Save",
                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}
