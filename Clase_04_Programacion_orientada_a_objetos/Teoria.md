# Clase 04 - Programacion Orientada a Objetos

## Objetivos de la Clase

- Incorporar los principales conceptos de la POO
- Adquirir las habilidades para modelar situaciones del mundo real a traves de la programacion orientada a objetos

## Que es un Paradigma

Un paradigma es todo aquel modelo, patron o ejemplo que debe seguirse en determinada situacion. En un sentido amplio, un paradigma es una teoria o conjunto de teorias que sirve de modelo a seguir para resolver problemas.

### Tipos de Paradigmas de Programacion

Existen varios paradigmas de programacion, cada uno con sus propias caracteristicas:

### Programacion Estructurada
- Programacion secuencial
- Usa ciclos y condicionales

### Programacion Funcional
- Las tareas son ejecutadas por funciones
- Composicion de funciones

### Programacion Orientada a Objetos
- Abstraccion de la realidad en objetos
- Comunicacion de objetos mediante mensajes

### Programacion Reactiva
- Observa flujos de datos asincronicos
- Reacciona frente a los cambios

## Programacion Orientada a Objetos (POO)

La programacion orientada a objetos es un paradigma de programacion que se centra en la creacion de objetos y su interaccion para resolver problemas de software.

En POO, los objetos representan entidades del mundo real, como personas, animales o vehiculos, y se organizan en clases que definen sus propiedades y comportamientos.

### Principios Fundamentales de POO

Para disenar sistemas eficientes y escalables, es necesario comprender los cuatro principios fundamentales de POO:

- Encapsulamiento
- Herencia
- Polimorfismo
- Abstraccion

## Que es un Objeto en Java

Un objeto es una instancia de una clase. Es una entidad que existe en tiempo de ejecucion y se crea a partir de una clase.

## Que es una Clase

Una clase es una plantilla que define las caracteristicas y el comportamiento de un objeto (real) en particular. Las clases se utilizan para modelar entidades del mundo real o conceptos abstractos.

Por ejemplo, a partir de una clase llamada "Persona", se pueden crear objetos individuales como "Juan", "Maria" o "Carlos", que serian instancias de la clase "Persona".

### Java: Un Lenguaje de Clases

En lenguajes de programacion previos a Java, como por ejemplo C, la unidad de desarrollo eran las funciones. Con la aparicion de C++ y la OOP, paso a un nivel mas avanzado, donde la unidad de desarrollo pasaron a ser clases.

### Componentes de una Clase

Una clase se compone de:

- Atributos: Las caracteristicas o propiedades del objeto
- Metodos: Los comportamientos o acciones que puede realizar
- Constructor: Metodo especial para crear instancias

## Estructura de una Clase

```java
[Modificador de acceso] class [Nombre de la clase] {
    // Atributos de la clase
    [modificador] tipo campo1;
    [modificador] tipo campoN;

    // Constructor(es) de la clase
    Constructor() {}

    // Metodos de la clase
    [modificador] tipo_retorno metodo1(parametros);
    [modificador] tipo_retorno metodoN(parametros);
}
```

Ejemplo practico:

```java
public class Estudiante {
    // Atributos
    private Integer id;
    private String nombreCompleto;
    private Float promedio;
    private Boolean presentismo;

    // Constructor vacio
    public Estudiante() {
    }

    // Constructor completo
    public Estudiante(Integer id, String nombreCompleto, Float promedio, Boolean presentismo) {
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.promedio = promedio;
        this.presentismo = presentismo;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Float getPromedio() {
        return promedio;
    }

    public void setPromedio(Float promedio) {
        this.promedio = promedio;
    }

    public Boolean getPresentismo() {
        return presentismo;
    }

    public void setPresentismo(Boolean presentismo) {
        this.presentismo = presentismo;
    }
}
```

## Creacion de Objetos (Instanciacion)

La creacion o instancia de una clase se logra a partir de un metodo especial llamado "constructor". El constructor se suele utilizar generalmente para inicializar los atributos de la clase.

Implicitamente existe un constructor vacio y ademas se pueden implementar otros con parametros.

### Constructor Vacio

```java
public Estudiante() {
}
```

### Constructor Completo

```java
public Estudiante(Integer id, String nombreCompleto, Float promedio, Boolean presentismo) {
    this.id = id;
    this.nombreCompleto = nombreCompleto;
    this.promedio = promedio;
    this.presentismo = presentismo;
}
```

### Instanciar un Objeto

```java
public class Main {
    public static void main(String[] args) {
        // Usando constructor completo
        Estudiante estudiante1 = new Estudiante(1001, "Maria Gonzalez", 8.5f, true);

        // Mostrando atributos usando getters
        System.out.println("ID: " + estudiante1.getId());
        System.out.println("Nombre: " + estudiante1.getNombreCompleto());
        System.out.println("Promedio: " + estudiante1.getPromedio());
        System.out.println("Presentismo: " + estudiante1.getPresentismo());
    }
}
```

## Getters y Setters

Si bien los constructores son metodos necesarios en una clase, aparecen otros metodos que se suelen incluir dentro de la creacion de una clase: setter y getter.

- Setter: Como su nombre lo indica, permite asignar (setear) valores a un atributo
- Getter: Permite obtener (leer) el valor de un determinado atributo

```java
// Setter
public void setNombre(String nombre) {
    this.nombre = nombre;
}

// Getter
public String getNombre() {
    return nombre;
}
```

## Comunicacion entre Objetos

El modelado de objetos no solo tiene en consideracion los objetos de un sistema, sino tambien sus interrelaciones.

Los objetos interactuan enviando mensajes unos a otros. Tras la recepcion de un mensaje el objeto actuara. La accion puede ser el envio de otros mensajes, el cambio de su estado, o la ejecucion de un metodo.

## Encapsulamiento

El encapsulamiento es el principio que permite proteger los datos y ocultar la informacion interna de un objeto, de manera que solo se pueda acceder a ellos a traves de metodos publicos especificos.

Los atributos y metodos privados de un objeto no estan disponibles para otros objetos, lo que garantiza la integridad de la informacion y evita que sea alterada accidental o intencionalmente.

Para encapsular datos se cuenta con los modificadores de acceso.

## Modificadores de Acceso

En la especificacion de una clase, se asigna un modificador de acceso a metodos o atributos. Con esto estamos indicando el nivel de acceso que va a tener cada componente.

Por convencion se suelen declarar atributos de manera privada y metodos publicos.

### Tipos de Modificadores

### private
Un metodo o atributo private solo estara disponible dentro de la misma clase.

```java
private String nombre;  // Solo accesible dentro de la clase
```

### protected
Cuando se utiliza protected en una clase, los metodos y atributos solo pueden ser accedidos por la/las clases (hijas) que heredan de ella (padre).

```java
protected String nombre;  // Accesible en la clase y sus hijas
```

### public
Tanto metodos como atributos estan disponibles por cualquier clase.

```java
public String nombre;  // Accesible desde cualquier lugar
```

### Tabla de Acceso

| Modificador | Misma clase | Clase que hereda | Clase que no hereda |
|-------------|-------------|------------------|---------------------|
| private     | Si          | No               | No                  |
| protected   | Si          | Si               | No                  |
| public      | Si          | Si               | Si                  |

### Importancia del Encapsulamiento

El encapsulamiento es importante porque:

- Protege los datos de accesos no autorizados
- Permite validar los datos antes de asignarlos
- Oculta la implementacion interna
- Facilita el mantenimiento del codigo

Ejemplo con validacion:

```java
public void setPromedio(Float promedio) {
    if (promedio >= 0 && promedio <= 10) {
        this.promedio = promedio;
    } else {
        System.out.println("Promedio invalido");
    }
}
```

## Herencia

La herencia permite crear nuevas clases a partir de clases existentes, reutilizando el codigo y los comportamientos de sus ancestros.

- La nueva clase se conoce como subclase, derivada o hija
- La clase original se llama superclase, base o padre

Con la herencia, se heredan los atributos y metodos (teniendo en cuenta los niveles de acceso) de las clases padres a los hijos. Ademas permite crear objetos especializados al anadir caracteristicas y comportamientos propios.

Nota importante: Toda clase en Java hereda de la clase Object.

### Tipos de Herencia

### Herencia Simple
Una clase hija hereda de una sola clase padre.

### Herencia Multiple
Una clase hereda de multiples clases padre. Java no soporta herencia multiple de clases, pero si de interfaces.

### Herencia Multinivel
Una clase hereda de otra que a su vez hereda de otra (cadena de herencia).

### Herencia Jerarquica
Multiples clases hijas heredan de una misma clase padre.

### Implementacion de Herencia

Para implementar herencia se usa la palabra clave extends:

```java
// Clase padre
public class Persona {
    private String nombre;
    private String apellido;

    public Persona() {
    }

    public Persona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
}
```

```java
// Clase hija
public class Alumno extends Persona {
    private String matricula;
    private Integer nota;
    private ArrayList<String> materias;

    public Alumno() {
        super();  // Llama al constructor del padre
    }

    public Alumno(String nombre, String apellido, String matricula, Integer nota) {
        super(nombre, apellido);  // Llama al constructor del padre con parametros
        this.matricula = matricula;
        this.nota = nota;
        this.materias = new ArrayList<>();
    }

    // Getters y setters especificos
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }
}
```

```java
// Otra clase hija
public class Profesor extends Persona {
    private ArrayList<Alumno> alumnos;

    public Profesor() {
        super();
    }

    public Profesor(String nombre, String apellido) {
        super(nombre, apellido);
        this.alumnos = new ArrayList<>();
    }

    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public void agregarAlumno(Alumno alumno) {
        this.alumnos.add(alumno);
    }
}
```

```java
// Otra clase hija
public class NoDocente extends Persona {
    private String area;  // Ejemplo: "Administracion", "Mantenimiento"

    public NoDocente() {
        super();
    }

    public NoDocente(String nombre, String apellido, String area) {
        super(nombre, apellido);
        this.area = area;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
}
```

### La Palabra Clave super

La palabra super se utiliza para referirse a la clase padre:

- super(): Llama al constructor de la clase padre
- super.metodo(): Llama a un metodo de la clase padre
- super.atributo: Accede a un atributo de la clase padre (si es accesible)
