# InscripcionTaller — Inscripción al taller

Aplicación Android para registrar participantes en talleres deportivos, desarrollada con Kotlin y Jetpack Compose.

## Datos de la práctica
- **Estudiante:** Leslie Yariveth Téllez Ortega
- **Matrícula:** 250683
- **Institución:** Universidad Tecnológica de Xicotepec de Juárez (UTXJ)
- **Programa:** T.S.U. en Desarrollo de Software Multiplataforma
- **Asignatura:** Desarrollo de Aplicaciones Móviles
- **Unidad:** III — Programación de aplicaciones móviles
- **Práctica:** Semana 9 — Réplica del formulario en otro contexto
- **Contexto:** Dígito 3 — Inscripción a un taller deportivo
- **Paquete:** `com.utxicotepec.inscripciontaller`

## Descripción
El proyecto adapta la estructura funcional de JC Form a un formulario de inscripción a talleres deportivos. Permite capturar datos personales, elegir una disciplina y agregar información opcional sobre padecimientos o alergias.

## Campos y validaciones
| Campo | Regla |
|---|---|
| Nombre | Obligatorio; máximo 30 caracteres |
| Apellidos | Obligatorio; máximo 30 caracteres |
| Edad | Obligatoria; mínimo 12 años |
| Fecha de nacimiento | Selección mediante calendario |
| Disciplina | Menú desplegable con Fútbol, Básquetbol y Voleibol |
| Padecimientos o alergias | Opcional; máximo 120 caracteres |
| Aviso de privacidad | Debe aceptarse para habilitar Inscribirme |

## Funcionalidades comprobadas
1. Pantalla inicial y título del formulario.
2. Contadores de caracteres.
3. Validación visual de Nombre y Apellidos obligatorios.
4. Validación de edad mínima de 12 años.
5. Selector de fecha de nacimiento.
6. Activación/desactivación del botón según el checkbox de privacidad.
7. Diálogo con el resumen de la inscripción.
8. Limpieza y restablecimiento del formulario.

## Tecnologías y componentes
- Kotlin, Jetpack Compose y Material 3.
- Android Studio.
- Componentes reutilizables adaptados de JC Form: `AntTextField`, `AntTfDate`, `DatePickerModal` y `AntDialogInfo`.
- `DropdownMenu` y `DropdownMenuItem` para seleccionar una de tres disciplinas.
- `Checkbox` e indicador de progreso.

## Estructura principal
```text
app/src/main/
├── java/com/utxicotepec/inscripciontaller/
│   ├── MainActivity.kt
│   ├── MainScreen.kt
│   ├── FormUtils.kt
│   ├── FakeUtils.kt
│   ├── Inscripcion.kt
│   └── ui/
│       ├── componentes/
│       │   ├── Date.kt
│       │   ├── Dialog.kt
│       │   └── Textfield.kt
│       └── theme/
└── res/
    ├── drawable/
    └── values/
```

## Cómo ejecutar
1. Clona el repositorio:
   ```bash
   git clone https://github.com/250683-less/InscripcionTaller.git
   ```
2. Abre el proyecto en Android Studio.
3. Espera a que finalice Gradle Sync.
4. Selecciona un emulador o dispositivo Android.
5. Ejecuta con **Run** o `Shift + F10`.

## Evidencias de las ocho pruebas
Las imágenes están en [`docs/capturas/`](docs/capturas/).

### 1. Inicio de la aplicación
![Inicio](docs/capturas/captura-01-inicio.png)

### 2. Contadores de caracteres
![Contadores](docs/capturas/captura-02-contadores.png)

### 3. Campos obligatorios
![Validación de obligatorios](docs/capturas/captura-03-obligatorios.png)

### 4. Edad mínima
![Edad mínima](docs/capturas/captura-04-edad-minima.png)

### 5. Selector de fecha
![Fecha seleccionada](docs/capturas/captura-05-fecha.png)

### 6. Checkbox de privacidad
**Desmarcado:**
![Botón deshabilitado](docs/capturas/captura-06-checkbox-deshabilitado.png)

**Marcado:**
![Botón habilitado](docs/capturas/captura-06b-checkbox-habilitado.png)

### 7. Diálogo de resumen
![Resumen](docs/capturas/captura-07-resumen.png)

### 8. Limpiar formulario
![Formulario limpio](docs/capturas/captura-08-limpiar.png)

## Punto extra: menú desplegable de tres alternativas

Se sustituyó el grupo de opciones anterior por un menú desplegable implementado con `DropdownMenu` y `DropdownMenuItem` de Material 3. El menú ofrece tres disciplinas: **Fútbol, Básquetbol y Voleibol**. La selección se conserva en el estado `selectedOption` y se utiliza en el resumen de inscripción.

![Menú desplegable con tres disciplinas](docs/capturas/captura-09-menu-desplegable.png)

## Resultado
Se realizaron las ocho comprobaciones funcionales de la práctica y se agregó la mejora del punto extra: el menú desplegable permite seleccionar una de tres disciplinas. Las capturas documentan la validación, selección, registro, resumen y limpieza del formulario.
