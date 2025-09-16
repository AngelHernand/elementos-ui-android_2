# 📱 Guía Detallada para Capturas de Pantalla

Esta guía te ayudará a tomar las mejores capturas de pantalla para documentar la aplicación en GitHub.

## 🚀 Preparación

### 1. **Configurar el Emulador**
- Usa un **Pixel 6** o dispositivo similar (resolución 1080x2400)
- **Orientación vertical** (portrait)
- **Zoom al 100%** para capturas nítidas

### 2. **Abrir la Aplicación**
- Ejecutar desde Android Studio
- Esperar que cargue completamente
- Verificar que la navegación inferior funcione

## 📸 Capturas Específicas

### 1. **main_screen.png** - Pantalla Principal
**Qué mostrar:**
- Fragment TextFields abierto (primera pantalla)
- Navigation bar inferior visible con 5 iconos
- Título "📝 TextFields (EditText)" visible
- Al menos 2-3 campos de texto visibles

**Cómo capturar:**
1. Abrir la app (se abre en TextFields por defecto)
2. Scroll hacia arriba para mostrar el título
3. Capturar pantalla completa

### 2. **textfields_fragment.png** - TextFields en Acción
**Qué mostrar:**
- Campos de texto **CON DATOS** ingresados
- Botón "Mostrar contenido de los campos" visible
- Área de resultado **CON CONTENIDO** mostrado

**Cómo capturar:**
1. Ingresar datos en los campos:
   - Texto básico: "Mi aplicación Android"
   - Email: "usuario@ejemplo.com"
   - Contraseña: "mipassword123"
   - Número: "42"
   - Multilínea: "Esta es una aplicación\nde ejemplo con múltiples\nlíneas de texto"
2. Presionar "Mostrar contenido de los campos"
3. Scroll para mostrar el resultado
4. Capturar

### 3. **buttons_fragment.png** - Botones Interactivos
**Qué mostrar:**
- Todos los tipos de botones visibles
- **Contador de clics con número > 0** (ej: "Total de clics: 15")
- ImageButtons y FAB visibles

**Cómo capturar:**
1. Navegar al fragment de Botones
2. Hacer clic en varios botones para aumentar el contador
3. Asegurar que el contador muestre un número > 10
4. Capturar pantalla completa

### 4. **selection_fragment.png** - Elementos de Selección
**Qué mostrar:**
- **CheckBoxes marcados** (al menos 2-3 opciones)
- **RadioButton seleccionado** (una opción)
- **Switches activados** (al menos 2)
- **Resultado mostrado** con las selecciones

**Cómo capturar:**
1. Navegar al fragment de Selección
2. Marcar: 🍕 Pizza, 🍔 Hamburguesa, 🌮 Tacos
3. Seleccionar: 🤖 Android
4. Activar: 🔔 Notificaciones y 🌙 Modo oscuro
5. Presionar "Mostrar Selecciones"
6. Scroll para mostrar el resultado completo
7. Capturar

### 5. **lists_fragment.png** - Lista Funcional
**Qué mostrar:**
- **RecyclerView con 4-6 elementos** visibles
- Contador que muestre "Elementos en la lista: X"
- Botones "Agregar" y "Limpiar" visibles
- Elementos con iconos diferentes

**Cómo capturar:**
1. Navegar al fragment de Listas
2. Presionar "Agregar" 5-6 veces para llenar la lista
3. Verificar que se muestren elementos variados
4. Capturar pantalla completa

### 6. **info_fragment.png** - Elementos de Información
**Qué mostrar:**
- **TextView dinámico** con hora actual
- **ImageView** (cambiar imagen 1-2 veces)
- **ProgressBar horizontal** con progreso (ej: 75%)
- **TextViews** con diferentes estilos visibles

**Cómo capturar:**
1. Navegar al fragment de Información
2. Cambiar imagen 1-2 veces
3. Usar botones para ajustar progreso a ~75%
4. Asegurar que el reloj esté visible y actualizado
5. Capturar pantalla completa

## 🛠️ Herramientas para Capturar

### **En el Emulador Android:**
1. **Botón de captura** en la barra lateral del emulador
2. **Teclas**: Ctrl + Shift + S (Windows/Linux) o Cmd + Shift + S (Mac)
3. **Android Studio**: Device File Explorer > Screenshots

### **Dispositivo Real:**
- **Android**: Botón Power + Volumen Abajo
- **Transferir**: USB, ADB, o Google Photos

## ✅ Checklist Final

Antes de subir a GitHub, verifica que:

- [ ] Todas las 6 capturas están tomadas
- [ ] Los archivos tienen los nombres correctos
- [ ] Las imágenes están en la carpeta `screenshots/`
- [ ] Se ve contenido interactivo en cada captura
- [ ] La navegación inferior es visible
- [ ] Las capturas son claras y legibles
- [ ] Los colores se ven bien

## 📁 Estructura Final

```
screenshots/
├── README.md (este archivo)
├── main_screen.png
├── textfields_fragment.png
├── buttons_fragment.png
├── selection_fragment.png
├── lists_fragment.png
└── info_fragment.png
```

¡Con estas capturas tu README en GitHub se verá profesional y mostrará toda la funcionalidad de la aplicación! 🚀