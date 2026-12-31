# Clase 04: Programación orientada a objetos

Código de la clase 4 del curso **Testing Automation con Java** (Ícaro), a cargo de la docente Aylén Baruj. En esta clase se trabajó con los principios de la programación orientada a objetos: clases y objetos, constructores, getters y setters, encapsulamiento y herencia.

## Contenidos de la clase

- Paradigmas de programación.
- Clases y objetos: atributos, métodos y constructores.
- Instanciación de objetos con `new`.
- Getters y setters.
- Encapsulamiento y modificadores de acceso (`private`, `protected`, `public`).
- Herencia con `extends` y `super`.

## Contenido de esta carpeta

```
Clase_04_Programacion_orientada_a_objetos/
├── Practica_12_Estudiante/Estudiante.java         → Clase con atributos, constructores, getters y setters
├── Practica_13_Instanciacion_Estudiante/Main.java → Creación de un objeto Estudiante
├── Practica_14_Encapsulamiento/Main.java          → Acceso a atributos privados mediante getters y setters
├── Practica_15_Herencia_simple/                   → Persona (clase padre), Alumno, Profesor, NoDocente y Main
└── Teoria.md                                      → Apunte teórico de la clase
```

La numeración de las prácticas continúa la de la clase 3. Las prácticas 13 y 14 utilizan la clase `Estudiante` de la práctica 12, por eso la importan con `import`.

**¿Cuesta entender la práctica 15?** Ver la [guía paso a paso](Practica_15_Herencia_simple/README.md).

## Requisitos

- **JDK 25** (versión utilizada en clase).
- **IntelliJ IDEA** (la versión gratuita Community es suficiente).

## Cómo obtener el código

Quienes ya clonaron el repositorio deben utilizar **Git | Update Project** en IntelliJ para descargar los contenidos nuevos. Luego, abrir la carpeta `Clase_04_Programacion_orientada_a_objetos` mediante **File | Open**.

Quienes todavía no lo clonaron deben seguir el [instructivo de clonado del repositorio](https://campus.icaro.org.ar/mod/forum/view.php?id=7781) con el siguiente enlace:

```
https://github.com/abaruj/icaro-testing-automation.git
```

## Cómo ejecutar las prácticas

Abrir el archivo `Main.java` de la práctica (13, 14 o 15) y hacer clic en el ícono verde de ejecución junto a `main`. La práctica 12 no tiene `main`: define la clase que usan las dos siguientes.
