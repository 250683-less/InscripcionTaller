package com.utxicotepec.inscripciontaller

import android.content.Context
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

fun convertMillisToDate(millis: Long): String {
    val dateFormatter = DateTimeFormatter
        .ofLocalizedDate(FormatStyle.SHORT)
        .withLocale(Locale.getDefault())

    return LocalDateTime.ofInstant(
        Instant.ofEpochMilli(millis),
        ZoneId.of("UTC")
    ).format(dateFormatter)
}

fun foundErrors(context: Context,
                name: String,
                surname: String,
                height: String): String? {
    return if (name.isBlank() || surname.isBlank() ||
        (height.toIntOrNull() ?: 0) < context.resources.getInteger(R.integer.height_min_value)) {
        context.getString(R.string.form_invalid)
    } else {
        return null
    }
}

fun inscripcionFormatter(inscripcion: Inscripcion): String {
    val result = StringBuilder()

    result.append("Nombre: ${inscripcion.nombre} ${inscripcion.apellidos}\n")
    result.append("Edad: ${inscripcion.edad} años\n")
    result.append("Fecha de nacimiento: ${convertMillisToDate(inscripcion.fechaNacimiento)}\n")
    result.append("Disciplina: ${inscripcion.disciplina}\n")
    result.append("Padecimientos o alergias: ${inscripcion.padecimientos}")

    return result.toString()
}
