# Clase 02: Introducción a Java y la JVM

Código de la clase 2 del curso **Testing Automation con Java** (Ícaro), a cargo de la docente Laura Fernández. En esta primera clase práctica se creó un proyecto en IntelliJ IDEA, se escribieron los primeros programas y se ejecutaron desde el IDE y desde la terminal.

## Contenidos de la clase

- Creación de un proyecto Java en IntelliJ IDEA y de una clase con método `main`.
- Impresión en consola con `System.out.println`.
- Tipos de datos básicos: textos (`String`), enteros (`int`), decimales (`double`), caracteres (`char`) y booleanos (`boolean`).
- Concatenación con `+` y diferencia entre suma y concatenación.
- Compilación y ejecución sin IDE, con `javac` y `java` en la terminal.

## Contenido de esta carpeta

```
Clase_02_Introduccion_a_Java_y_JVM/
├── Practica_01/Main.java   → Programa "Hola mundo"
├── Practica_02/Main.java   → Impresión de distintos tipos de datos, suma y concatenación
├── Practica_03/Main.java   → Ficha de presentación construida con textos y números
├── Practica_04/Main.java   → Compilación y ejecución desde la terminal
├── Tarea_Foro/             → Tarea del foro: outputs y concatenado
│   ├── Ejercicio_1/Presentacion.java
│   ├── Ejercicio_2/Main.java
│   ├── Ejercicio_3/Main.java
│   └── README.md           → Resolución explicada, con outputs
└── Teoria.md               → Apunte teórico de la clase
```

Cada práctica se encuentra en su propio paquete, de modo que cada una tiene su clase `Main` sin conflictos con las demás. Los comentarios del código (`//`) explican los temas vistos en clase.

## Requisitos

- **JDK 25** (versión utilizada en clase).
- **IntelliJ IDEA** (la versión gratuita Community es suficiente).

## Cómo obtener el código

El procedimiento completo se describe en el instructivo de la clase: [Instructivo: clonar el repositorio de la clase 2 y abrirlo en IntelliJ](https://campus.icaro.org.ar/mod/forum/view.php?id=7781).

En resumen: en la pantalla de bienvenida de IntelliJ, hacer clic en **Clone Repository**, pegar el siguiente enlace y hacer clic en **Clone**:

```
https://github.com/abaruj/icaro-testing-automation.git
```

Luego, abrir la carpeta `Clase_02_Introduccion_a_Java_y_JVM` mediante **File | Open**. Para incorporar los contenidos de las clases siguientes, utilizar **Git | Update Project**.

## Cómo ejecutar las prácticas

**Desde IntelliJ:** abrir el archivo `Main.java` de la práctica y hacer clic en el ícono verde de ejecución junto a `main`. La salida se muestra en la consola.

**Desde la terminal** (Práctica 4), ubicados en la carpeta `Clase_02_Introduccion_a_Java_y_JVM`:

```
javac Practica_04/Main.java
java Practica_04.Main
```

`javac` compila el programa y genera el archivo `Main.class` (bytecode). `java` lo ejecuta: se indica el paquete y la clase separados por un punto, sin la extensión `.java`. Ambos comandos se ejecutan desde la carpeta de la clase, no desde el interior de `Practica_04`.

## Aspectos a recordar

- Java distingue mayúsculas de minúsculas: se escribe `System`, no `system`.
- Cada instrucción finaliza con `;`.
- Los textos se escriben entre comillas dobles (`"Hola"`) y los caracteres entre comillas simples (`'A'`).
- El archivo lleva el mismo nombre que la clase: `public class Main` se guarda en `Main.java`.
- `10 + 5` imprime `15`, mientras que `"10" + "5"` imprime `105`: con textos, el operador `+` concatena.
- El orden importa: `"Javier " + 4 + 3` imprime `Javier 43`, porque Java evalúa de izquierda a derecha y ya está concatenando. Para sumar primero, se utilizan paréntesis: `"Javier " + (4 + 3)` imprime `Javier 7`.

## Problemas frecuentes

Los errores más habituales y sus soluciones se encuentran en la sección **Problemas frecuentes** del [instructivo](https://campus.icaro.org.ar/mod/forum/view.php?id=7781). Ante cualquier otro error, copiar el mensaje completo y publicarlo en el foro de la clase.
