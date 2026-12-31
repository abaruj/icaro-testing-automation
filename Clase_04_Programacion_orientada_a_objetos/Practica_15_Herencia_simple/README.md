# Práctica 15: Herencia, paso a paso

Esta guía es para quienes recién empiezan a programar. Se puede leer con el código abierto al lado.

## ¿Qué problema resuelve?

En una escuela hay **alumnos**, **profesores** y **no docentes**. Todos tienen nombre y apellido.

Sin herencia, habría que escribir `nombre` y `apellido` tres veces. Con herencia se escriben **una sola vez**, en una clase general llamada `Persona`, y las demás los reciben de ella.

```
                Persona
          (nombre, apellido)
          /        |         \
     Alumno     Profesor     NoDocente
   (matrícula,  (lista de     (área)
    nota,        alumnos)
    materias)
```

Se lee así: un Alumno **es una** Persona, un Profesor **es una** Persona y un NoDocente **es una** Persona.

## Palabras que vamos a usar

| Palabra | Qué significa | Ejemplo cotidiano |
|---|---|---|
| Clase | El molde | El formulario de inscripción en blanco |
| Objeto | Algo creado con ese molde | El formulario completado por Juan |
| Atributo | Un dato del objeto | El nombre |
| Método | Algo que el objeto puede hacer | Agregar una materia |
| Constructor | Lo que se ejecuta al crear el objeto | Completar el formulario |
| `extends` | "Hereda de" | Alumno es una Persona |
| `super` | "La clase padre" | Pedirle a Persona que guarde el nombre |

## Paso 1: `Persona.java`, la clase padre

Guarda lo que todos tienen en común.

```java
public class Persona {
    private String nombre;
    private String apellido;
```

`private` significa que esos datos solo se pueden usar dentro de `Persona`. Para leerlos desde afuera se usan los métodos `getNombre()` y `getApellido()`.

```java
public Persona(String nombre, String apellido){
    this.nombre = nombre;
    this.apellido = apellido;
}
```

Este es el constructor: recibe un nombre y un apellido y los guarda. `this.nombre` es el dato del objeto; `nombre`, a secas, es el que acaba de llegar.

## Paso 2: `Alumno.java`, una clase hija

```java
public class Alumno extends Persona {
    private String matricula;
    private Double nota;
    private ArrayList<String> materias;
```

`extends Persona` hace que `Alumno` reciba todo lo de `Persona`. Aquí solo se escribe lo **propio** del alumno. `ArrayList<String>` es una lista de textos.

```java
public Alumno(String nombre, String apellido, String matricula) {
    super(nombre, apellido);
    this.matricula = matricula;
    this.nota = 0.0;
    this.materias = new ArrayList<>();
}
```

1. `super(nombre, apellido)` le pasa el nombre y el apellido a `Persona` para que los guarde.
2. La matrícula la guarda el propio alumno.
3. La nota empieza en 0 y la lista de materias, vacía.

## Paso 3: `Profesor.java`

```java
public class Profesor extends Persona {
    private ArrayList<Alumno> alumnos;
```

Es una Persona que además tiene una **lista de alumnos**. El método `agregarAlumno` suma un alumno a esa lista.

## Paso 4: `NoDocente.java`

Es una Persona que además tiene un **área**, por ejemplo "Administración".

## Paso 5: `Main.java`, donde todo se usa

`Main` es el único archivo que se ejecuta. Las otras cuatro clases son moldes.

**1. Crear un alumno y cargarle materias:**

```java
Alumno alumno1 = new Alumno("Juan", "Perez", "A-2024-001");
alumno1.agregarMateria("Matemática");
alumno1.agregarMateria("Programación");
```

**2. Crear un profesor y asignarle ese alumno:**

```java
Profesor profesor1 = new Profesor("Ana ", "Martinez");
profesor1.agregarAlumno(alumno1);
```

**3. Crear un no docente:**

```java
NoDocente noDocente1 = new NoDocente("Carlos ", "Lopez", "Administración");
```

**4. Mostrar la información:**

```java
System.out.println("Nombre: " + alumno1.getNombre());
```

`Alumno` no tiene escrito `getNombre()`, pero puede usarlo porque lo **heredó** de `Persona`.

## Paso 6: ejecutar

Abrir `Main.java` y hacer clic en el ícono verde junto a `main`. La consola muestra:

```
=========ALUMNO==========
Nombre: Juan
Matricula: A-2024-001
==========PROFESOR==============
Nombre: Ana Martinez
Cantidad de alumnos: 1
========NO DOCENTE=============
Nombre Carlos Lopez
Area: Administración
```

## Para practicar

1. Agregar una tercera materia a `alumno1`.
2. Crear `alumno2`, asignarlo a `profesor1` y ejecutar: la cantidad de alumnos debe ser 2.
3. Mostrar el apellido del alumno con `getApellido()`.

## Errores frecuentes

| Mensaje o situación | Qué revisar |
|---|---|
| `cannot find symbol` | Un nombre mal escrito. Java distingue mayúsculas de minúsculas. |
| `has private access` | Se intentó usar un atributo `private` directamente. Usar el método `get`. |
| `';' expected` | Falta un `;` al final de una línea. |
| El nombre y el apellido salen pegados | Falta un espacio entre las comillas: `" "`. |
