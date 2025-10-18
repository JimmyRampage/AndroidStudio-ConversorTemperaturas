# Conversor de Temperatura para Android

Esta es una sencilla aplicación para Android desarrollada en Java que permite a los usuarios convertir valores de temperatura entre grados Celsius, Kelvin y Fahrenheit en tiempo real.

## 🚀 Características

*   **Conversión en Tiempo Real**: Los valores se actualizan automáticamente en todos los campos a medida que el usuario escribe en una de las unidades.
*   **Tres Unidades de Medida**: Soporte completo para conversiones entre:
    *   Celsius (°C)
    *   Kelvin (K)
    *   Fahrenheit (°F)
*   **Controles de Ajuste**: Botones de incremento (`+`) y decremento (`-`) para modificar los valores de temperatura de forma rápida y precisa.
*   **Interfaz de Usuario Intuitiva**: Un diseño limpio y organizado en `ConstraintLayout` y `LinearLayout` para una experiencia de usuario fluida.
*   **Manejo de Foco**: La lógica de conversión detecta qué campo de texto está activo (`.hasFocus()`) para realizar el cálculo correcto.
*   **Prevención de Bucles**: Implementa un mecanismo de control (`boolean updating`) para evitar bucles infinitos durante la actualización del texto.

## 🛠️ Tecnologías Utilizadas

*   **Lenguaje**: Java
*   **Framework**: Android SDK Nativo
*   **Componentes de UI**: `EditText`, `Button`, `TextView`, `ConstraintLayout`, `LinearLayout`.
*   **Manejo de Eventos**: `TextWatcher` para la escucha activa de texto y `android:onClick` para los botones.

## ⚙️ Cómo funciona la lógica principal

La `MainActivity.java` inicializa los tres campos de `EditText` y les asigna un único `TextWatcher`.

Cuando el texto cambia en cualquier campo, el `TextWatcher` dispara el método `conversionLogic()`. Este método comprueba qué campo tiene el foco y, tras validar la entrada, llama a la función `conversions()` con el tipo y valor adecuados.

La función `conversions()` realiza los cálculos matemáticos necesarios y actualiza los dos campos de texto restantes, formateando el resultado a dos decimales.
