
package com.utxicotepec.inscripciontaller

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.utxicotepec.inscripciontaller.ui.componentes.AntTfDate
import com.utxicotepec.inscripciontaller.ui.componentes.DatePickerModal
import com.utxicotepec.inscripciontaller.ui.theme.InscripcionTallerTheme
import com.utxicotepec.inscripciontaller.ui.theme.Typography
import kotlinx.coroutines.launch

@Preview(showBackground = true)
@Composable
fun MainPreview() {
    InscripcionTallerTheme {
        MainView(
            modifier = Modifier.padding(top = 24.dp),
            isClean = false,
            onCleaned = {},
            onError = {},
            onSave = {}
        )
    }
}

@Composable
fun MainView(
    modifier: Modifier = Modifier,
    isClean: Boolean = false,
    onCleaned: () -> Unit,
    onError: (String) -> Unit,
    onSave: (Inscripcion) -> Unit
) {

    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val focus = LocalFocusManager.current

    var nameValue by remember { mutableStateOf("") }
    var surnameValue by remember { mutableStateOf("") }
    var ageValue by remember { mutableStateOf("") }

    var showDatePicker by remember { mutableStateOf(false) }
    var dateValue by remember { mutableStateOf<Long?>(null) }

    var notesValue by remember { mutableStateOf("") }
    var isAgree by remember { mutableStateOf(false) }
    var inProgress by remember { mutableStateOf(false) }

    var showValidationErrors by remember {
        mutableStateOf(false)
    }

    // Opciones de disciplinas
    val profiles = stringArrayResource(R.array.profiles)

    var selectedOption by remember {
        mutableStateOf(profiles.first())
    }

    // Estado del menú
    var expanded by remember {
        mutableStateOf(false)
    }

    // Limpiar formulario
    LaunchedEffect(isClean) {
        if (isClean) {
            nameValue = ""
            surnameValue = ""
            ageValue = ""
            dateValue = null
            notesValue = ""
            selectedOption = profiles.first()
            isAgree = false
            showDatePicker = false
            showValidationErrors = false
            expanded = false

            onCleaned()
        }
    }

    // Registrar inscripción
    val saveFun = {
        if (!inProgress) {

            focus.clearFocus()
            showValidationErrors = true
            inProgress = true

            scope.launch {
                try {

                    val errors = foundErrors(
                        context,
                        nameValue,
                        surnameValue,
                        ageValue
                    )

                    if (errors == null) {

                        simulateDelayLong()

                        val inscripcion = Inscripcion(
                            nameValue,
                            surnameValue,
                            ageValue.toInt(),
                            dateValue ?: 0L,
                            selectedOption,
                            notesValue
                        )

                        onSave(inscripcion)

                    } else {
                        onError(errors)
                    }

                } finally {
                    inProgress = false
                }
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    horizontal = dimensionResource(
                        R.dimen.common_padding_default
                    )
                )
        ) {

            // Encabezado
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = stringResource(R.string.form_title),
                    modifier = Modifier.weight(1f),
                    style = Typography.titleLarge
                )
            }

            // Formulario
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .imePadding()
                    .verticalScroll(rememberScrollState())
            ) {

                // Nombre
                RegistrationNameField(
                    value = nameValue,
                    labelRes = R.string.hint_name,
                    iconRes = R.drawable.ic_person,
                    isError = showValidationErrors &&
                            nameValue.isBlank(),
                    onValueChange = {
                        nameValue = it
                    }
                )

                // Apellidos
                RegistrationNameField(
                    value = surnameValue,
                    labelRes = R.string.hint_surname,
                    iconRes = R.drawable.ic_person,
                    isError = showValidationErrors &&
                            surnameValue.isBlank(),
                    onValueChange = {
                        surnameValue = it
                    }
                )

                // Edad y fecha de nacimiento
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = dimensionResource(
                                R.dimen.common_padding_min
                            )
                        ),
                    horizontalArrangement = Arrangement.spacedBy(
                        dimensionResource(
                            R.dimen.common_padding_default
                        )
                    )
                ) {

                    // Edad
                    com.utxicotepec.inscripciontaller.ui.componentes.AntTextField(
                        modifier = Modifier.weight(40f),
                        labelRes = R.string.hint_height,
                        iconRes = R.drawable.ic_height,
                        maxLengthRes = R.integer.height_max_length,
                        minValue = integerResource(
                            R.integer.height_min_value
                        ),
                        errorRes = R.string.error_min_height_valid,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        ),
                        isClean = isClean,
                        paddingTop = dimensionResource(
                            R.dimen.common_padding_none
                        ),
                        onValueChange = {
                            ageValue = it
                        }
                    )

                    // Fecha de nacimiento
                    AntTfDate(
                        modifier = Modifier.weight(60f),
                        labelRes = R.string.hint_birth_date,
                        selectedDate = dateValue
                    ) {
                        showDatePicker = true
                    }
                }

                // Calendario
                if (showDatePicker) {
                    DatePickerModal(
                        onDateSelected = {
                            dateValue = it
                        },
                        onDismiss = {
                            showDatePicker = false
                        }
                    )
                }

                // Disciplina - Menú desplegable
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            dimensionResource(
                                R.dimen.common_padding_min
                            )
                        )
                ) {

                    Text(
                        text = stringResource(
                            R.string.section_occupation
                        ),
                        style = Typography.labelLarge
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Box(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        // Campo que muestra la opción seleccionada
                        OutlinedTextField(
                            value = selectedOption,
                            onValueChange = {},
                            readOnly = true,
                            enabled = true,
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("Selecciona una disciplina")
                            },
                            trailingIcon = {
                                Text(
                                    if (expanded) "▲" else "▼"
                                )
                            },
                            singleLine = true
                        )

                        // Capa transparente que detecta el toque
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .clickable {
                                    expanded = !expanded
                                }
                        )

                        // Opciones del menú
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = {
                                expanded = false
                            }
                        ) {

                            profiles.forEach { option ->

                                DropdownMenuItem(
                                    text = {
                                        Text(option)
                                    },
                                    onClick = {
                                        selectedOption = option
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                // Padecimientos o alergias
                com.utxicotepec.inscripciontaller.ui.componentes.AntTextField(
                    labelRes = R.string.hint_notes,
                    iconRes = R.drawable.ic_notes,
                    maxLengthRes = R.integer.notes_max_length,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done
                    ),
                    singleLine = false,
                    isRequired = false,
                    isClean = isClean,
                    paddingTop = dimensionResource(
                        R.dimen.common_padding_none
                    ),
                    onValueChange = {
                        notesValue = it
                    }
                )

                // Aviso de privacidad
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = stringResource(R.string.cb_agree),
                        modifier = Modifier.clickable {
                            isAgree = !isAgree
                        }
                    )

                    Checkbox(
                        checked = isAgree,
                        onCheckedChange = {
                            isAgree = it
                        }
                    )
                }

                // Botón de inscripción
                Button(
                    onClick = {
                        saveFun()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            vertical = dimensionResource(
                                R.dimen.common_padding_default
                            )
                        ),
                    enabled = isAgree && !inProgress
                ) {

                    Icon(
                        painter = painterResource(
                            R.drawable.ic_check
                        ),
                        contentDescription = null
                    )

                    Text(
                        text = stringResource(
                            R.string.btn_register
                        )
                    )
                }
            }
        }

        // Indicador de progreso
        if (inProgress) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        colorResource(
                            R.color.progress_background
                        )
                    )
                    .clickable(
                        interactionSource = null,
                        indication = null
                    ) {},
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator()
            }
        }
    }
}

// Campo de texto con validación externa
@Composable
fun RegistrationNameField(
    value: String,
    labelRes: Int,
    iconRes: Int,
    isError: Boolean,
    onValueChange: (String) -> Unit
) {

    val maxLength = integerResource(
        R.integer.name_max_length
    )

    OutlinedTextField(
        value = value,
        onValueChange = {
            if (it.length <= maxLength) {
                onValueChange(it)
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                top = dimensionResource(
                    R.dimen.common_padding_min
                )
            ),
        label = {
            Text(
                text = stringResource(labelRes),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        leadingIcon = {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null
            )
        },
        isError = isError,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Words,
            imeAction = ImeAction.Next
        ),
        supportingText = {
            Row {

                Text(
                    text = stringResource(
                        R.string.supporting_required
                    )
                )

                Spacer(
                    modifier = Modifier.weight(1f)
                )

                Text(
                    text = "${value.length}/$maxLength"
                )
            }
        }
    )
}
