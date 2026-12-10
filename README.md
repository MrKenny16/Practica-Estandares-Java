# Práctica de aplicación de estándares de codificación en Java.

## Parte II: Revisión de estándares de codificación

### Actividad 1. Identificación de errores en `src/producto.java`

| N | Error encontrado | Corrección propuesta |
|---|---|---|
| 1 | **Nombre de clase y archivo en minúsculas** (`public class producto` en `producto.java`): viola la convención *UpperCamelCase* (PascalCase) para clases en Java. | Renombrar la clase a `Producto` y el archivo a `Producto.java`. |
| 2 | **Nombre de variable de instancia en mayúsculas** (`CODIGO`): el formato `MAYUSCULAS` se reserva únicamente para constantes (`static final`), no para atributos de instancia. | Cambiar el nombre del atributo a `codigo` usando *lowerCamelCase*. |
| 3 | **Nombres de variables iniciando con mayúscula** (`Nombre`, `Precio`): los atributos y variables deben iniciar con minúscula según el estándar de Java. | Renombrar los atributos a `nombre` y `precio` usando *lowerCamelCase*. |
| 4 | **Falta de encapsulamiento** (`public String CODIGO`, `public String Nombre`, `public double Precio`): exponer atributos como `public` permite modificar el estado interno sin validación ni control. | Declarar los atributos como `private` y proporcionar métodos `getter` y `setter` con las validaciones correspondientes. |
| 5 | **Nombre de método iniciando con mayúscula** (`public void Mostrar()`): los métodos deben nombrarse en *lowerCamelCase* y describir claramente su acción. | Renombrar el método a `mostrarInformacion()` (o `mostrar()`). |
| 6 | **Nombres de parámetros poco descriptivos (legibilidad)** (`String c, String n, double p`): los identificadores de una sola letra dificultan entender qué representa cada dato. | Usar nombres descriptivos (`String codigo, String nombre, double precio`) y asignarlos explícitamente con `this.codigo = codigo;`, etc. |
| 7 | **Ausencia total de sangría (indentación)**: todas las líneas del archivo están alineadas a la izquierda, impidiendo distinguir la jerarquía de bloques (clase, constructor y métodos). | Aplicar sangría consistente en cada nivel de bloque (2 espacios según el estándar de codificación de Google para Java). |
| 8 | **Formato deficiente de espaciado**: faltan espacios antes de las llaves de apertura (`class producto{`, `double p){`, `Mostrar(){`), después de las comas (`c,String n,double p`) y alrededor del operador de asignación (`CODIGO=c;`). | Colocar un espacio antes de `{`, un espacio después de cada `,` y espacios alrededor de `=` (por ejemplo: `public Producto(String codigo, String nombre, double precio) {` y `this.codigo = codigo;`). |
| 9 | **Ausencia de declaración de paquete (`package`)**: la clase se encuentra en el paquete por defecto, lo cual dificulta la organización y reutilización en proyectos reales. | Organizar la clase dentro de un paquete en minúsculas siguiendo la convención de dominio invertido, por ejemplo: `package com.tienda.model;`. |
| 10 | **Falta de documentación Javadoc y salida incompleta (legibilidad)**: no existen comentarios Javadoc que documenten la clase, constructor ni métodos, y `Mostrar()` solo imprime el valor de `CODIGO` sin etiquetas ni el resto de atributos. | Agregar documentación Javadoc a la clase, constructor y métodos públicos, e imprimir todos los atributos con etiquetas claras y formato legible. |
