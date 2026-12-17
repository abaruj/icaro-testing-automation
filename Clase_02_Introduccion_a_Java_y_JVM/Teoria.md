# Clase 02 - Introduccion a Java y JVM

## Objetivos de la Clase

- Aprender que es Java
- Adquirir conceptos basicos de JVM
- Aplicar conocimientos mediante practicas guiadas

## Que es Java

Java es un lenguaje de programacion de proposito general y orientado a objetos. Fue desarrollado por Sun Microsystems (ahora propiedad de Oracle) en la decada de 1990. Java se caracteriza por ser portatil, seguro y robusto, y ha ganado popularidad debido a su capacidad para ejecutarse en diferentes plataformas sin necesidad de recompilar el codigo fuente.

Es uno de los lenguajes mas utilizados en el mundo del desarrollo de software, especialmente en aplicaciones empresariales, desarrollo Android y automatizacion de pruebas.

## Por que Java

### Robustez

Un programa es robusto si se mantiene funcional aun en circunstancias que no fueron previstas. Un programa que genere un error no recuperable en tiempo de ejecucion tan pronto como el usuario ingrese inadvertidamente un comando incorrecto no sera robusto.

Java implementa todo un sistema de gestion de errores mediante las palabras reservadas throw, try, catch, permitiendo un correcto manejo de errores y evitando que el programa falle de manera inesperada.

### Flexibilidad

Dentro de la industria informatica, se define a la flexibilidad como la capacidad de un desarrollo a modificarse y ser funcional en prestaciones mas complejas.

Dentro del paquete de frameworks disponibles para Java, hay inmensas posibilidades de agregar prestaciones constantemente a lo que sea que se este desarrollando. Por ejemplo, se puede desarrollar un servidor con Spring Boot y luego agregarle toda una etapa de autenticacion con Spring Security.

### Multiplataforma

Java tiene la capacidad de correr en cualquier entorno (Mac, Windows, Linux, etc.). Esto es lo que se conoce como lenguaje multiplataforma.

Esta caracteristica se resume en la frase: "Write once, run anywhere" (Escribelo una vez, ejecutalo en cualquier parte).

### Otras Caracteristicas

- Facil de aprender
- Versatil
- Orientado a objetos
- Extensa comunidad y soporte
- Gran funcionalidad

### Donde esta presente Java

Java esta presente en multiples ambitos de la tecnologia: aplicaciones empresariales, aplicaciones moviles Android, sistemas embebidos, aplicaciones web, servidores, videojuegos, herramientas de desarrollo, y por supuesto, automatizacion de pruebas.

## Compilacion e Interpretacion

### Que es la Compilacion

Un compilador es un software encargado de tomar el codigo fuente escrito en algun lenguaje de programacion, realiza la deteccion de errores, y si no aparecen, traduce el programa integramente a codigo de maquina para guardarlo en un archivo ejecutable.

Ventajas del codigo compilado:
- Rapido en tiempo de ejecucion
- Deteccion de errores antes de ejecutar
- Codigo fuente protegido

### Que es la Interpretacion

Los interpretes son programas que, a diferencia de un compilador, no leen todo el codigo como un todo, sino que leen linea por linea, la analizan y luego se ejecuta. De este modo, cada analisis se produce durante la ejecucion del programa.

Caracteristicas del codigo interpretado:
- Mas lento en ejecucion
- Deteccion de errores en tiempo de ejecucion
- Codigo fuente liberado

### Java: Compilado e Interpretado

Java es un lenguaje compilado e interpretado (o parcialmente compilado). Esto significa que combina ambas tecnicas para obtener lo mejor de cada una.

El proceso funciona de la siguiente manera:

1. El compilador de Java (javac) compila el codigo fuente (archivos .java) a un codigo intermedio llamado bytecode, disponible en archivos .class
2. Luego, la JVM interpreta ese archivo y lo ejecuta en cualquier plataforma y sistema operativo que tenga instalada la JVM

Este proceso permite que el codigo Java sea portable entre diferentes sistemas operativos sin necesidad de recompilacion.

## Java Virtual Machine (JVM)

### Definicion

La Maquina Virtual Java (JVM) es el entorno en el que se ejecutan los programas Java. No es otra cosa que un software que simula una computadora, pudiendo ejecutar programas dentro de la misma, como dentro de cualquier otro sistema.

### Funcionamiento

La JVM actua como una capa de abstraccion entre el codigo Java compilado (bytecode) y el sistema operativo subyacente. Esto permite que el mismo bytecode se ejecute en cualquier plataforma que tenga una JVM instalada.

El proceso completo es:

1. El programador escribe codigo fuente en archivos .java
2. El compilador javac transforma el codigo fuente en bytecode, generando archivos .class
3. La JVM interpreta y ejecuta el bytecode en tiempo de ejecucion
4. La JVM traduce el bytecode a instrucciones especificas del sistema operativo

## Herramientas para Trabajar con Java

### Java Development Kit (JDK)

JDK es el kit de desarrollo de Java que contiene las herramientas y librerias necesarias para crear y ejecutar aplicaciones de Java. Si no se tiene instalado ningun JDK no se podra hacer ninguna aplicacion.

El JDK incluye las siguientes herramientas principales:

- javac: Es el compilador de Java y es el que se encarga de traducir el codigo fuente que escribimos en Java a ByteCode
- java: Es el lanzador de aplicaciones en Java, ejecuta el codigo ByteCode a partir de los archivos .class
- javadoc: Permite la generacion de documentacion automatica en formato HTML, a partir de comentarios establecidos en el codigo de la aplicacion
- jdb: Debugger, se emplea para depurar y mejorar el codigo de una aplicacion
- jar: Herramienta empleada para crear y gestionar archivos de empaquetado JAR

### Java Runtime Environment (JRE)

JRE (entorno de ejecucion de Java) permite la ejecucion de programas en Java. Contiene la JVM y las bibliotecas necesarias para ejecutar aplicaciones Java, pero no incluye las herramientas de desarrollo como el compilador.

### Verificacion de la Instalacion

Habiendo instalado las herramientas y el JDK, se debe comprobar que el sistema reconoce Java como herramienta. Para ello, se ejecuta el comando:

```bash
java --version
```

Debiendo obtener una salida similar a:

```
java version "11.0.12" 2021-07-20 LTS
Java(TM) SE Runtime Environment 18.9 (build 11.0.12+8-LTS-237)
Java HotSpot(TM) 64-Bit Server VM 18.9 (build 11.0.12+8-LTS-237, mixed mode)
```

## Configuracion del Entorno de Desarrollo

### Creacion de un Nuevo Proyecto en IntelliJ IDEA

Opcion 1: Projects -> New Project

Opcion 2: Abrir IntelliJ IDEA -> Menu Principal -> File -> New -> Project

### Configuracion del Proyecto

Al crear un nuevo proyecto se deben configurar los siguientes parametros:

- Name: Nombre del proyecto (ej: HolaMundo)
- Location: Seleccionar la carpeta donde se guardara el proyecto
- Language: Java
- Build System: IntelliJ
- JDK: Seleccionar el JDK instalado

### Estructura Inicial del Proyecto

Al crear un proyecto en IntelliJ IDEA, se genera automaticamente una estructura de carpetas que incluye:

- Carpeta src: Contiene el codigo fuente
- Carpeta out: Contiene los archivos compilados
- Archivos de configuracion del proyecto

## Estructura Basica de un Programa Java

### La Clase Principal

Todo programa Java debe tener al menos una clase. Una clase es un contenedor que agrupa codigo relacionado.

```java
public class Main {
    // Contenido de la clase
}
```

### El Metodo main

El metodo main es el punto de entrada de cualquier aplicacion Java. La JVM busca este metodo para comenzar la ejecucion del programa.

```java
public static void main(String[] args) {
    // Codigo a ejecutar
}
```

Los componentes del metodo main son:

- public: El metodo es accesible desde cualquier lugar
- static: El metodo pertenece a la clase, no a una instancia
- void: El metodo no retorna ningun valor
- main: Nombre obligatorio del metodo de entrada
- String[] args: Array de argumentos de linea de comandos

### Imprimir en Consola

Para mostrar informacion en la consola se utiliza System.out.println():

```java
System.out.println("Hola Mundo!");
```

Esta instruccion imprime el texto entre comillas y agrega un salto de linea al final.

## Tipos de Datos en la Salida

Al imprimir diferentes tipos de datos por consola, se deben observar las siguientes reglas:

```java
System.out.println("Texto");        // String - Los textos van entre comillas dobles
System.out.println(10);             // int - Los numeros no llevan comillas
System.out.println(3.14);           // double - Los decimales tampoco llevan comillas
System.out.println('c');            // char - Los caracteres van entre comillas simples
System.out.println(true);           // boolean - Valores logicos sin comillas
```

## Concatenacion de Cadenas

El operador + permite unir (concatenar) cadenas de texto y otros valores:

```java
System.out.println("Dia " + 1 + " - " + "Lunes");
```

El proceso de concatenacion funciona de la siguiente manera:
- "Dia " + 1 produce "Dia 1"
- "Dia 1" + " - " + "Lunes" produce "Dia 1 - Lunes"

Cuando se concatena un String con otro tipo de dato, Java convierte automaticamente el valor a String.

## Compilacion y Ejecucion Manual

### Sin IDE: Usando la Terminal

Si no se dispone de un IDE, se puede compilar y ejecutar Java directamente desde la terminal.

### Crear el Archivo Fuente

Crear un archivo con extension .java (ejemplo: Saludo.java):

```java
public class Saludo {
    public static void main(String[] args) {
        System.out.println("Hola desde la terminal!");
    }
}
```

### Abrir la Terminal

- Windows: CMD o PowerShell
- Mac/Linux: Terminal

### Compilar el Programa

Para compilar el archivo Java:

```bash
javac Saludo.java
```

Esto genera un archivo Saludo.class con el bytecode.

### Ejecutar el Programa

Para ejecutar el programa compilado:

```bash
java Saludo
```

No se incluye la extension .class al ejecutar.

## Paquetes en Java

### Definicion

Un paquete (package) es un mecanismo de organizacion que agrupa clases relacionadas. Los paquetes ayudan a evitar conflictos de nombres y a organizar el codigo de manera logica.

### Declaracion

La declaracion del paquete debe ser la primera linea del archivo:

```java
package Practica_01;
```

### Convenciones de Nombres

Los nombres de paquetes suelen escribirse en minusculas y seguir la convencion de dominio invertido para proyectos profesionales (por ejemplo, com.empresa.proyecto).

## Buenas Practicas

### Nombres de Clases

Los nombres de clases deben comenzar con mayuscula y usar CamelCase para palabras compuestas (ejemplo: HolaMundo, MiPrimeraClase).

### Indentacion

El codigo debe estar correctamente indentado para mejorar la legibilidad. Cada nivel de anidacion debe tener una indentacion consistente.

### Comentarios

Es recomendable documentar el codigo con comentarios que expliquen la logica implementada:

```java
// Comentario de una linea

/*
 * Comentario
 * de multiples
 * lineas
 */
```
