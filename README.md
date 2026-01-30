# 🏃‍♂️ Monitor de actividad física y sensores

> **Aplicación Android desarrollada en Kotlin que permite el registro de sesiones deportivas y la monitorización de intensidad en tiempo real utilizando el acelerómetro del dispositivo.**

---

|               Registro de actividad               |                                                                             Monitorización del sensor                                                                             |
|:----------------------------------------------------:|:------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------:|
| <img src="images/main_activity.png" width="120"> | <img src="images/sensor_no_movement.png" width="120"> <img src="images/sensor_soft_movement.png" width="120"> <img src="images/sensor_intense_movement.png" width="120"> |

---

## 📖 Descripción del proyecto

Este proyecto consiste en una herramienta para deportistas que combina la persistencia de datos local con la interacción directa con el hardware del dispositivo.

La aplicación permite al usuario registrar manualmente sus sesiones y visualizar un histórico. Además, incluye un **modo sensor** que recibe el contexto de la actividad y proporciona feedback visual (imágenes y colores) en tiempo real según la intensidad del movimiento físico.

## 🚀 Funcionalidades y lógica implementada

Se han aplicado conceptos de desarrollo móvil para cumplir con los estándares de calidad:

* **⚡ Monitorización en tiempo real:** Uso de `SensorManager` para capturar datos del acelerómetro.
* **🔄 Comunicación entre pantallas:** Implementación de **Intents con extras** para transferir el nombre de la actividad desde el formulario al monitor de sensores (`Preparing: Free mode | Preparing: Activity`).
* **📊 Cálculo de intensidad:** Se lleva a cabo un cálculo ($\sqrt{x^2 + y^2 + z^2}$) y una estructura de control `when` para clasificar el movimiento en tres estados (sin movimiento, suave, intenso).
* **🎨 Feedback visual dinámico:** La interfaz reacciona al movimiento cambiando tanto la imagen central (`ImageView`) como el color de fondo (`BackgroundColor`) para una experiencia inmersiva.
* **📋 Gestión de listas:** Uso de `RecyclerView` con un `Adapter` personalizado y `CardView` para una visualización clara y moderna del historial..
* **🛡️ Estabilidad:** Sistema de *throttle* (limita las actualizaciones a una cada 500 ms) para evitar que la interfaz “parpadee” cuando hay muchos cambios seguidos y hace que la app funcione de forma más fluida y estable. Además, el sistema valida tanto nulos como cadenas vacías o espacios.

## 📂 Arquitectura del proyecto

El código sigue una estructura modular y limpia:

| Paquete | Responsabilidad                                                                                                                                              |
| :--- |:-------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **`model`** | **Datos:** Clase `ActivitySession` que define la estructura de las sesiones registradas.                                                                     |
| **`adapter`** | **UI Binding:** Clase `ActivitySessionAdapter` que vincula los datos con el `RecyclerView`.                                                                  |
| **`root`** | **Actividades:** `MainActivity` (gestión de formularios y navegación) y `SensorActivity` (gestión de la lógica relacionada con el hardware del dispositivo). |

## 🛠️ Stack tecnológico

* **Lenguaje:** Kotlin.
* **SDK:** Android API 34.
* **Componentes:** RecyclerView, CardView, Intents (putExtra/getExtra).
* **Sensores:** Acelerómetro (hardware).

## 🧠 Aspectos clave de la implementación

### 1. Transferencia de datos (Intents)
La aplicación no solo navega entre pantallas, sino que transporta información. El nombre de la actividad introducido en la `MainActivity` se envía dentro del Intent y se recupera en la `SensorActivity` para personalizar la experiencia del usuario.

### 2. Lógica del sensor y UX
Para reducir el ruido de los sensores, se ha aplicado un sistema de límites que permite diferenciar entre la gravedad del dispositivo y los movimientos reales. Además, se gestiona el ciclo de vida (`onResume`/`onPause`) para activar o detener el sensor cuando la app está o no visible, ayudando a ahorrar batería y mejorar el rendimiento.

### 3. Código limpio
El proyecto sigue buenas prácticas de programación: inicialización segura de variables, separación de lógica en funciones (`initViews`, `setupListeners`) y manejo de errores (validaciones de formularios nulos).

### 4. Manejo de recursos
Uso de `strings.xml` para todos los textos de la aplicación, facilitando la escalabilidad y localización.

## 🚀 Cómo ejecutar el proyecto

1.  **Clonación y apertura:**
    * Clona el repositorio en tu equipo.
    * Abre el proyecto utilizando Android Studio.
2.  **Configuración de la actividad:**
    * En la pantalla principal, introduce el nombre de la actividad en el campo de texto (ej. "Running", "Gimnasio").
    * **Nota**: Si dejas el campo vacío, la aplicación asignará automáticamente el nombre *"Free mode"*.
    * Pulsa el botón *"Modo sensor"* para iniciar la monitorización.
3.  **Prueba del sensor (Acelerómetro):**
    * Dispositivo físico: Agita el teléfono para ver los cambios de estado en tiempo real.
    * Emulador de Android:
    *   1. Haz clic en los tres puntos (...) de la barra de herramientas del emulador.
    *   2. Ve a la sección `Virtual Sensors > Accelerometer`. 3. Mueve los ejes *X, Y, Z* para simular movimiento y observa la respuesta en la app.

---

*Repo creado como parte de mi aprendizaje en desarrollo Android con Kotlin. ¡Todo feedback es bienvenido!*