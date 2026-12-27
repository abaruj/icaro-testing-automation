# Clase 03: Datos y estructuras de control

Código de la clase 3 del curso **Testing Automation con Java** (Ícaro), a cargo de la docente Laura Fernández. En esta clase se trabajó con variables y tipos de datos, colecciones, operadores, estructuras condicionales y repetitivas, y lectura de datos ingresados por teclado con la clase `Scanner`.

## Contenidos de la clase

- Variables: declaración e inicialización. Java como lenguaje tipado.
- Tipos de datos primitivos (`int`, `double`, `char`, `boolean`, entre otros) y referenciados (`String`).
- Colecciones: arrays (tamaño fijo) y `ArrayList` (tamaño dinámico).
- Operadores aritméticos, relacionales y lógicos.
- Estructuras condicionales: `if`, `else if`, `else` y `switch`.
- Estructuras repetitivas: `while`, `do-while` y `for`.
- Ingreso de datos por teclado con la clase `Scanner`.

## Contenido de esta carpeta

```
Clase_03_Datos_y_estructuras_de_control/
├── Practica_05_Impresion_de_datos/Main.java            → Variables de distintos tipos e impresión en consola
├── Practica_06_Almacenamiento_fijo_dinamico/Main.java  → Array (tamaño fijo) y ArrayList (tamaño dinámico)
├── Practica_07_Operadores/Main.java                    → Operadores aritméticos, relacionales y lógicos
├── Practica_08_Condicionales/Main.java                 → if-else y switch
├── Practica_09_Bucles/Main.java                        → Bucles while, do-while y for
├── Practica_10_Clase_Scanner/Main.java                 → Lectura de datos por teclado con Scanner
├── Practica_11_Ingreso_numero_Condicional/Main.java    → Ejemplo integrador: do-while con Scanner y contador
├── TipoDeDatos.java                                    → Declaración, inicialización y tipos de datos
└── Teoria.md                                           → Apunte teórico de la clase
```

La numeración de las prácticas continúa la de la clase 2. Cada práctica se encuentra en su propio paquete, de modo que cada una tiene su clase `Main` sin conflictos con las demás.

## Requisitos

- **JDK 25** (versión utilizada en clase).
- **IntelliJ IDEA** (la versión gratuita Community es suficiente).

## Cómo obtener el código

Quienes ya clonaron el repositorio en la clase 2 deben utilizar **Git | Update Project** en IntelliJ para descargar los contenidos nuevos. Luego, abrir la carpeta `Clase_03_Datos_y_estructuras_de_control` mediante **File | Open**.

Quienes todavía no lo clonaron deben seguir el [instructivo de clonado del repositorio](https://campus.icaro.org.ar/mod/forum/view.php?id=7781) con el siguiente enlace:

```
https://github.com/abaruj/icaro-testing-automation.git
```

## Cómo ejecutar las prácticas

Abrir el archivo `Main.java` de la práctica y hacer clic en el ícono verde de ejecución junto a `main`. La salida se muestra en la consola.

En las prácticas 10 y 11, el programa espera que se ingresen datos: hacer clic dentro de la consola de IntelliJ, escribir el valor y presionar **Enter**.

## Aspectos a recordar

- Toda variable tiene un tipo, que se indica al declararla: `int edad = 25;`.
- Los índices de un array comienzan en 0: `temperaturas[0]` es el primer elemento.
- Un array tiene un tamaño fijo; un `ArrayList` crece a medida que se agregan elementos con `add`.
- La división entre enteros descarta los decimales: `10 / 3` da `3`. El operador `%` devuelve el resto: `10 % 3` da `1`.
- Para comparar se utiliza `==` (dos signos); un solo `=` asigna un valor.
- En un `switch`, cada `case` debe terminar con `break`; de lo contrario, la ejecución continúa en el caso siguiente.
- `while` evalúa la condición antes de cada vuelta, por lo que puede no ejecutarse nunca. `do-while` la evalúa al final, por lo que se ejecuta al menos una vez.
- Si la variable del bucle no se actualiza (por ejemplo, falta `i++`), el bucle no termina nunca.
- Se debe cerrar el `Scanner` al terminar de usarlo: `sc.close();`.

## Problemas frecuentes

- **`InputMismatchException` al ingresar un decimal:** según la configuración regional del equipo, `Scanner` espera la coma (`1,75`) o el punto (`1.75`) como separador decimal. Si una de las dos opciones genera el error, probar con la otra.
- **`InputMismatchException` al ingresar un número:** se escribió un texto donde el programa esperaba un número, o viceversa.
- **El nombre queda incompleto:** `sc.next()` lee una sola palabra. Si se escribe "Ana María", solo se toma "Ana".
- **El programa queda "colgado":** probablemente está esperando un dato. Hacer clic en la consola y escribirlo.

Ante cualquier otro error, copiar el mensaje completo y publicarlo en el foro de la clase.
