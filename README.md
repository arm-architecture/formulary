# Aplicación Android Formulary

Una aplicación de Android sencilla y moderna construida con Kotlin que demuestra la comunicación entre actividades y el manejo de formularios utilizando Intents de Android y la API de Resultado de Actividad (Activity Result API).

---

## Características

1. **Actividad Principal ([MainActivity.kt](file:///home/tryhackme/AndroidStudioProjects/Formulary/app/src/main/java/com/example/formulary/MainActivity.kt)):**
   - Muestra una pantalla de bienvenida / inicio con un botón para abrir el formulario de estudiantes.
   - Escucha los resultados devueltos por la actividad del formulario y actualiza dinámicamente las vistas de texto de la interfaz para mostrar la información capturada (**Nombre**, **Correo electrónico** e **ID de estudiante**).

2. **Actividad de Formulario de Estudiante ([FormActivity.kt](file:///home/tryhackme/AndroidStudioProjects/Formulary/app/src/main/java/com/example/formulary/FormActivity.kt)):**
   - Proporciona campos de entrada de formulario (`EditText`) para que los usuarios ingresen:
     - Nombre
     - Dirección de correo electrónico
     - ID de estudiante
   - Valida que todos los campos estén llenos antes de enviarlos.
   - Devuelve los datos ingresados de forma segura a `MainActivity` utilizando Intents de resultado.

---

## Pila Tecnológica y Arquitectura

- **Lenguaje:** Kotlin
- **Kit de UI:** Vistas de Android (ConstraintLayout, temas Material 3, soporte Edge-to-Edge)
- **Navegación y Paso de Datos:** Intents explícitos y `ActivityResultContracts.StartActivityForResult()`
- **Sistema de Compilación:** Gradle con Kotlin DSL (`build.gradle.kts`)

---

## Entendiendo los Intents en Android

Un **Intent** es un objeto de mensajería que se utiliza para solicitar una acción a otro componente de la aplicación (como una Actividad, Servicio, BroadcastReceiver o ContentProvider).

### Propósito de un Intent
- **Navegación entre componentes:** Para realizar la transición o navegar de una pantalla (`Activity`) a otra.
- **Paso de datos:** Para transportar datos (extras) entre componentes (por ejemplo, pasar los datos del formulario de estudiante de vuelta a la actividad principal).
- **Ejecución de acciones:** Para activar acciones a nivel de sistema o de aplicación (por ejemplo, abrir un navegador web, enviar un correo electrónico o marcar un número de teléfono).

### Cómo Funcionan los Intents
Los Intents se dividen principalmente en dos tipos:
1. **Intents Explícitos:** Especifican exactamente la clase del componente de destino que se va a invocar proporcionando el contexto de la aplicación y la clase de destino (por ejemplo, `Intent(this, FormActivity::class.java)`). Se utilizan principalmente para la navegación dentro de tu propia aplicación.
2. **Intents Imícitos:** No nombran un componente de destino específico; en su lugar, declaran una acción general a realizar (por ejemplo, ver una URL o capturar una foto), lo que permite al sistema operativo Android resolver qué aplicación o componente puede manejarla.

### Cómo se Utilizan los Intents en Este Proyecto
1. **Lanzar `FormActivity`:** En [MainActivity.kt](file:///home/tryhackme/AndroidStudioProjects/Formulary/app/src/main/java/com/example/formulary/MainActivity.kt), se crea un intent explícito para navegar desde `MainActivity` hacia `FormActivity`:
   ```kotlin
   val intent = Intent(this, FormActivity::class.java)
   formLauncher.launch(intent)
   ```
2. **Devolver Datos desde `FormActivity`:** En [FormActivity.kt](file:///home/tryhackme/AndroidStudioProjects/Formulary/app/src/main/java/com/example/formulary/FormActivity.kt), se llena un intent de resultado con los extras de los datos del formulario (`EXTRA_NAME`, `EXTRA_EMAIL`, `EXTRA_STUDENT_ID`), se devuelve mediante `setResult()` y se finaliza la actividad:
   ```kotlin
   val resultIntent = Intent().apply {
       putExtra("EXTRA_NAME", name)
       putExtra("EXTRA_EMAIL", email)
       putExtra("EXTRA_STUDENT_ID", studentId)
   }
   setResult(RESULT_OK, resultIntent)
   finish()
   ```

---

## Estructura del Proyecto

```
Formulary/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/formulary/
│   │   │   ├── MainActivity.kt        # Pantalla principal que muestra los datos capturados y el botón
│   │   │   └── FormActivity.kt        # Pantalla de formulario para ingresar los detalles del estudiante
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml  # Diseño para MainActivity
│   │   │   │   └── activity_form.xml  # Diseño para FormActivity
│   │   │   └── values/                # Cadenas, temas y colores
│   │   └── AndroidManifest.xml        # Manifiesto de la aplicación que declara las actividades
└── build.gradle.kts
```

---

## Cómo Compilar y Ejecutar

### Prerrequisitos
- [Android Studio](https://developer.android.com/studio) (se recomienda la última versión estable)
- Android SDK (compileSdk/targetSdk configurados a la última plataforma de Android)
- Un dispositivo virtual Android (emulador) o un dispositivo Android físico con la depuración USB habilitada.

### Pasos para Ejecutar

1. **Clonar o Abrir el Proyecto:**
   - Abre Android Studio, selecciona **Open** y elige el directorio raíz de `Formulary` (`/home/tryhackme/AndroidStudioProjects/Formulary`).

2. **Sincronizar Gradle:**
   - Permite que Android Studio sincronice automáticamente el proyecto con los archivos de Gradle (o haz clic en **File > Sync Project with Gradle Files**).

3. **Ejecutar la Aplicación:**
   - Selecciona tu dispositivo de destino (emulador o teléfono conectado) en el menú desplegable de dispositivos en Android Studio.
   - Haz clic en el botón **Run** (icono de reproducción verde, o `Shift + F10`), o ejecuta la tarea de compilación mediante la terminal:
     ```bash
     ./gradlew app:assembleDebug
     ```

4. **Usar la Aplicación:**
   - Toca **"Open Formulary"** en la pantalla principal.
   - Ingresa tu Nombre, Correo electrónico e ID de estudiante en el formulario y toca **"Submit Formulary"**.
   - Visualiza la información capturada con éxito mostrada de vuelta en la pantalla de `MainActivity`.
