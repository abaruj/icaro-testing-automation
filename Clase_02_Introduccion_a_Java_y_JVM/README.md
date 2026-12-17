# Clase 02: Introducción a Java y la JVM

Código de la clase 2 del curso **Testing Automation con Java** (Ícaro), con la profe Aylén Baruj. Es nuestra primera clase con código: creamos un proyecto en IntelliJ, escribimos nuestros primeros programas y los corrimos desde el IDE y desde la terminal.

## Qué vimos

- Crear un proyecto Java en IntelliJ IDEA y una clase con método `main`.
- Imprimir en consola con `System.out.println`.
- Tipos de datos básicos: textos (`String`), enteros (`int`), decimales (`double`), caracteres (`char`) y booleanos (`boolean`).
- Concatenar con `+`, y la diferencia entre sumar y concatenar.
- Compilar y ejecutar sin IDE, con `javac` y `java` en la terminal.

## Qué hay en esta carpeta

```
Clase_02_Introduccion_a_Java_y_JVM/
├── Practica_01/Main.java   → Hola mundo, nuestro primer programa
├── Practica_02/Main.java   → Imprimir distintos tipos de datos, y sumar o concatenar
├── Practica_03/Main.java   → Mi ficha: presentarse concatenando textos y números
├── Practica_04/Main.java   → Compilar y ejecutar desde la terminal
└── Teoria.md               → El apunte teórico de la clase
```

Cada práctica está en su propio paquete, así cada una tiene su `Main` sin chocar con las otras. Los comentarios que dejamos en el código (`//`) explican lo que vimos en clase.

## Lo que necesitás

- **JDK 25** (el que usamos en clase).
- **IntelliJ IDEA** (la versión Community gratuita alcanza).
- **Git**, si vas a clonar el repo. Lo bajás de [git-scm.com](https://git-scm.com/downloads).

## Cómo traerte el código

La forma rápida, desde IntelliJ: en la pantalla de bienvenida hacé click en **Clone Repository** (o en el menú **Git | Clone**), pegá este link y hacé click en **Clone**:

```
https://github.com/abaruj/icaro-testing-automation.git
```

O desde la terminal:

```
git clone https://github.com/abaruj/icaro-testing-automation.git
```

Después abrí en IntelliJ la carpeta `Clase_02_Introduccion_a_Java_y_JVM` con **File | Open**. Es la carpeta que tiene el proyecto de esta clase.

¿Nunca usaste GitHub? Seguí el paso a paso completo, desde crear la cuenta hasta clonar: [Cómo traerte el repo de la clase 2 desde GitHub]([PEGAR ACÁ EL LINK AL INSTRUCTIVO EN ÍCARO]).

Para traerte lo de las próximas clases: **Git | Update Project** en IntelliJ, o `git pull` en la terminal.

## Cómo correr las prácticas

**Desde IntelliJ:** abrí el `Main.java` de la práctica y hacé click en el play verde al lado del `main`. La salida aparece en la consola de abajo.

**Desde la terminal** (Práctica 4), parado en la carpeta `Clase_02_Introduccion_a_Java_y_JVM`:

```
javac Practica_04/Main.java
java Practica_04.Main
```

`javac` compila y crea el `Main.class` (el bytecode). `java` lo ejecuta: va con punto entre paquete y clase, y sin `.java` al final. Siempre parado en la carpeta de la clase, no adentro de `Practica_04`.

## Para recordar

- Java distingue mayúsculas: es `System`, no `system`.
- Cada instrucción termina en `;`.
- Los textos van entre comillas dobles (`"Hola"`) y los caracteres entre comillas simples (`'A'`).
- El archivo se llama igual que la clase: `public class Main` va en `Main.java`.
- `10 + 5` imprime `15`, pero `"10" + "5"` imprime `105`: con textos, el `+` concatena.
- Ojo con el orden: `"Javier " + 4 + 3` imprime `Javier 43`, porque Java lee de izquierda a derecha y ya está concatenando. Si querés que sume, usá paréntesis: `"Javier " + (4 + 3)` imprime `Javier 7`.

## Si algo no anda

Los errores más comunes (Git que no se reconoce, IntelliJ sin JDK, el play verde que no aparece, `Could not find or load main class`) están explicados con su solución en la sección **Problemas comunes** del [paso a paso]([PEGAR ACÁ EL LINK AL INSTRUCTIVO EN ÍCARO]). Si no encontrás el tuyo, copiá el mensaje de error tal cual y mandalo al foro de la clase.
