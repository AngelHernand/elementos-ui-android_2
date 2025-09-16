# HW2 - Aplicación Android de Elementos UI

Una aplicación Android desarrollada en Kotlin que demuestra el uso de diferentes elementos de interfaz de usuario a través de 5 fragments interactivos.

## � Capturas de Pantalla

<div align="center">

### Pantalla Principal y TextFields
![Pantalla Principal](screenshots/main_screen.png) ![TextFields Fragment](screenshots/textfields_fragment.png)

### Botones y Elementos de Selección  
![Botones Fragment](screenshots/buttons_fragment.png) ![Selección Fragment](screenshots/selection_fragment.png)

### Listas e Información
![Listas Fragment](screenshots/lists_fragment.png) ![Información Fragment](screenshots/info_fragment.png)

</div>

> **📸 Nota**: Las capturas de pantalla muestran la aplicación funcionando en un emulador Android. Cada fragment demuestra elementos UI interactivos y funcionales.

## �📋 Descripción del Proyecto

Esta aplicación educativa presenta una implementación completa de los elementos UI más comunes en Android, organizados en 5 fragments distintos con navegación entre ellos. Cada fragment incluye ejemplos funcionales, explicaciones y demostraciones interactivas.

## 🚀 Características Principales

### 🏗️ Arquitectura
- **MainActivity** con Navigation Component
- **5 Fragments** especializados en diferentes elementos UI
- **ViewBinding** para acceso type-safe a las vistas
- **Material Design 3** para un diseño moderno
- **Bottom Navigation** para navegación intuitiva

### 📱 Fragments Implementados

#### 1. 📝 TextFields Fragment
- **EditText básico** con diferentes tipos de entrada
- **Material TextInputLayout** con hints y validación
- **Campos especializados**: email, contraseña, numérico, multilínea
- **Demostración interactiva** que muestra el contenido de todos los campos

#### 2. 🔘 Botones Fragment
- **Button y MaterialButton** con diferentes estilos
- **ImageButton** con iconos del sistema
- **FloatingActionButton** (FAB)
- **Contador de clics** para demostrar interactividad
- **Toasts** informativos para cada acción

#### 3. ☑️ Elementos de Selección Fragment
- **CheckBox** para selección múltiple (comidas favoritas)
- **RadioButton** en RadioGroup para selección única (plataformas)
- **Switch** para configuraciones de activar/desactivar
- **Resumen dinámico** de todas las selecciones

#### 4. 📋 Listas Fragment
- **RecyclerView** con LinearLayoutManager
- **Custom Adapter** con ViewBinding
- **Elementos dinámicos** generados aleatoriamente
- **Funcionalidad de agregar/eliminar** elementos
- **UI responsiva** con mensaje de lista vacía

#### 5. ℹ️ Elementos de Información Fragment
- **TextView** con diferentes estilos y formatos
- **ImageView** con cambio dinámico de imágenes
- **ProgressBar** horizontal e indeterminado
- **Actualización en tiempo real** (reloj dinámico)
- **Simulación de carga** automática

## 🛠️ Tecnologías Utilizadas

- **Lenguaje**: Kotlin
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 36
- **Architecture Components**:
  - Navigation Component
  - ViewBinding
  - Fragment
- **UI Framework**: Material Design 3
- **Build System**: Gradle con Kotlin DSL

## 📦 Dependencias Principales

```kotlin
implementation(libs.androidx.core.ktx)
implementation(libs.androidx.appcompat)
implementation(libs.material)
implementation(libs.androidx.activity)
implementation(libs.androidx.constraintlayout)
implementation(libs.androidx.fragment.ktx)
implementation(libs.androidx.navigation.fragment.ktx)
implementation(libs.androidx.navigation.ui.ktx)
```

## 🏃‍♂️ Instrucciones de Instalación y Ejecución

### Prerrequisitos
- Android Studio Hedgehog (2023.1.1) o superior
- JDK 11 o superior
- Android SDK con nivel API 24+

### Pasos para ejecutar

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/tu-usuario/HW2.git
   cd HW2
   ```

2. **Abrir en Android Studio**
   - Abrir Android Studio
   - Seleccionar "Open an existing project"
   - Navegar y seleccionar la carpeta del proyecto

3. **Sincronizar dependencias**
   - Android Studio automáticamente sincronizará las dependencias
   - Si no, hacer clic en "Sync Now" en la barra superior

4. **Ejecutar la aplicación**
   - Conectar un dispositivo Android o iniciar un emulador
   - Hacer clic en el botón "Run" (▶️) o presionar Shift + F10

### 🧪 Cómo probar la aplicación

1. **Navegación**: Usa la barra de navegación inferior para cambiar entre fragments
2. **TextFields**: Ingresa diferentes tipos de texto y presiona "Mostrar contenido"
3. **Botones**: Interactúa con todos los botones y observa el contador de clics
4. **Selección**: Marca diferentes opciones y presiona "Mostrar Selecciones"
5. **Listas**: Agrega elementos, elimínalos individualmente o limpia la lista
6. **Información**: Observa el reloj en tiempo real, cambia imágenes y simula carga

## 🎯 Funcionalidades Destacadas

### 🔄 Navegación Fluida
- Bottom Navigation con iconos intuitivos
- Navigation Component para transiciones suaves
- Estado persistente entre fragments

### 💡 Interactividad Completa
- Todos los elementos son funcionales
- Feedback inmediato al usuario (Toasts, actualizaciones visuales)
- Validación y manejo de estados

### 🎨 Diseño Moderno
- Material Design 3 guidelines
- Uso consistente de colores y tipografía
- Cards y elevación para jerarquía visual
- Responsive design para diferentes tamaños de pantalla

## � Guía de Capturas de Pantalla

### 🎯 Cómo tomar las capturas para GitHub

1. **Abrir la aplicación** en el emulador Android
2. **Navegar por cada fragment** usando los iconos de la barra inferior
3. **Interactuar con los elementos** para mostrar su funcionalidad
4. **Tomar capturas** de cada fragment en acción

### 📱 Capturas Requeridas

| Archivo | Descripción | Contenido a Mostrar |
|---------|-------------|-------------------|
| `main_screen.png` | Pantalla principal | Navigation bar y primer fragment |
| `textfields_fragment.png` | Fragment TextFields | Campos de texto con datos ingresados |
| `buttons_fragment.png` | Fragment Botones | Contador de clics con valor > 0 |
| `selection_fragment.png` | Fragment Selección | Opciones marcadas y resumen visible |
| `lists_fragment.png` | Fragment Listas | RecyclerView con varios elementos |
| `info_fragment.png` | Fragment Información | ProgressBar, reloj y elementos activos |

### 💡 Tips para mejores capturas
- **Usa datos de ejemplo** realistas en los campos de texto
- **Interactúa con botones** para mostrar el contador funcionando
- **Selecciona varias opciones** en checkboxes y radio buttons
- **Agrega elementos** a la lista antes de capturar
- **Activa el progreso** en el ProgressBar

### 📁 Ubicación
Guarda todas las capturas en la carpeta `screenshots/` en la raíz del proyecto.

## �🚧 Dificultades Encontradas y Soluciones

### 1. **Configuración de Navigation Component**
- **Dificultad**: Configurar correctamente el grafo de navegación y bottom navigation
- **Solución**: Usar Navigation Safe Args y setupWithNavController() para sincronización automática

### 2. **ViewBinding en Fragments**
- **Dificultad**: Manejo correcto del lifecycle de ViewBinding en fragments
- **Solución**: Implementar el patrón recomendado con `_binding` nullable y cleanup en onDestroyView()

### 3. **RecyclerView con eliminación de elementos**
- **Dificultad**: Actualizar correctamente el adapter al eliminar elementos
- **Solución**: Usar notifyItemRemoved() con el índice correcto y manejar la lista mutable

### 4. **Actualización en tiempo real del TextView**
- **Dificultad**: Crear un reloj que se actualice continuamente sin afectar performance
- **Solución**: Usar Handler con Looper.getMainLooper() y cleanup adecuado en onDestroyView()

## 🔍 Hallazgos Importantes

### 1. **Performance en RecyclerView**
- RecyclerView es significativamente más eficiente que ListView para listas grandes
- El patrón ViewHolder con ViewBinding mejora el rendimiento considerablemente

### 2. **Navigation Component Benefits**
- Simplifica enormemente la navegación entre fragments
- Manejo automático del back stack
- Type-safe navigation con Safe Args

### 3. **Material Design 3**
- Consistencia visual automática con theme-aware components
- Mejor accesibilidad out-of-the-box
- Adaptive layouts para diferentes dispositivos

### 4. **Fragment Lifecycle**
- Importancia crítica del cleanup en onDestroyView()
- ViewBinding requiere manejo explícito del lifecycle
- Handler callbacks deben ser removidos para evitar memory leaks

## 📱 Estructura del Proyecto

```
app/
├── src/main/
│   ├── java/com/example/hw2/
│   │   ├── MainActivity.kt
│   │   ├── fragments/
│   │   │   ├── TextFieldsFragment.kt
│   │   │   ├── ButtonsFragment.kt
│   │   │   ├── SelectionFragment.kt
│   │   │   ├── ListsFragment.kt
│   │   │   └── InfoFragment.kt
│   │   ├── adapters/
│   │   │   └── ListAdapter.kt
│   │   └── data/
│   │       └── ListItem.kt
│   └── res/
│       ├── layout/
│       │   ├── activity_main.xml
│       │   ├── fragment_text_fields.xml
│       │   ├── fragment_buttons.xml
│       │   ├── fragment_selection.xml
│       │   ├── fragment_lists.xml
│       │   ├── fragment_info.xml
│       │   └── item_list.xml
│       ├── menu/
│       │   └── bottom_nav_menu.xml
│       └── navigation/
│           └── nav_graph.xml
```

## 🎓 Conceptos Aprendidos

- **Navigation Component**: Sistema de navegación moderno y type-safe
- **ViewBinding**: Alternativa moderna a findViewById()
- **Material Design 3**: Principios de diseño actual de Google
- **Fragment Lifecycle**: Gestión correcta del ciclo de vida
- **RecyclerView Pattern**: Implementación eficiente de listas
- **Handler & Runnable**: Operaciones asíncronas en UI thread

## 🔄 Posibles Mejoras Futuras

- [ ] Implementar ViewModel para manejo de estado
- [ ] Agregar animaciones de transición entre fragments
- [ ] Incluir Room Database para persistencia
- [ ] Añadir soporte para modo oscuro
- [ ] Implementar tests unitarios y de UI
- [ ] Agregar más tipos de ProgressBar (circular determinado)

---

## 👨‍💻 Autor

Desarrollado como proyecto educativo para demostrar el uso de elementos UI en Android con Kotlin.

## 📄 Licencia

Este proyecto es de uso educativo y está disponible bajo licencia MIT.