# Clase 03 - Datos y Estructuras de Control

## Objetivos de la Clase

- Conocer los distintos tipos de datos en Java
- Aplicar estructuras de control a nuestros proyectos

## Que es un Dato

Un dato es una representacion simbolica de un atributo o una variable. Se trata de un valor o una referencia, para luego ser procesado y de esta forma construir informacion dentro de una solucion, o en el desarrollo de un algoritmo.

En la mayoria de los casos, los datos son simples medios para llegar a informacion significativa para las personas, o encontrar la solucion de un problema.

Por ejemplo, a partir de una fecha de nacimiento (dato) podemos obtener informacion como: la edad de la persona, si es mayor de edad, si puede acceder a ciertos servicios, etc.

## Datos, Informacion y Conocimiento

Existe una jerarquia entre estos tres conceptos:

1. Datos: Son numeros, textos o registros en bruto, sin procesar
2. Informacion: Surge cuando los datos se organizan y procesan con un sentido
3. Conocimiento: Surge cuando interpretamos la informacion y sacamos conclusiones

En resumen: los datos son brutos, la informacion es organizada y el conocimiento son las conclusiones que extraemos.

## Variables en Programacion

Los datos se almacenan en variables. Las variables son espacios de memoria donde se almacenan valores, los cuales pueden cambiar a lo largo del programa.

### Java es un Lenguaje Tipado

Java es un lenguaje tipado o fuertemente tipado. Esto quiere decir que al declarar una variable se debe especificar el tipo de dato del valor que va a almacenar, y ese tipo no puede cambiar a lo largo del programa.

A diferencia de los lenguajes no tipados, donde las variables no estan asociadas con un tipo de dato especifico durante la declaracion.

### Creacion de una Variable

A nivel codigo, las variables deben pasar por dos etapas:

### Declaracion

Este proceso consiste en "avisar" que tipo de variable vamos a usar, y que nombre le vamos a dar:

```java
int count;
```

En este caso, estamos avisando que vamos a usar una variable del tipo int, llamada "count".

### Inicializacion

Este proceso consiste en darle valor a la variable:

```java
count = 100;
```

En este caso, a la variable del tipo entero llamada "count" declarada previamente le asignamos el valor de 100.

Tambien se puede declarar e inicializar en una sola linea:

```java
int count = 100;
```

## Tipos de Datos

En los lenguajes existen dos tipos de datos:

- Primitivos
- Compuestos / Estructurados / Referenciados

### Datos Primitivos

Son tipos de datos con dimension y caracteristicas preestablecidas dentro del lenguaje. Cuando se crea alguna de estas variables, el sistema le asigna una direccion y una dimension especifica.

Por ejemplo, si en una variable del tipo entero almacenamos el numero 1, en el sistema este valor ocupa lo mismo que si guardamos una cifra de 7 digitos (ej: 5.000.000).

### Datos Referenciados

El principal detalle de estos datos es que no tienen dimension especifica por su condicion. Se les asigna una direccion donde el dato comienza a guardarse, y a medida que su dimension cambia, el sistema lo actualiza.

Por ejemplo, en un String, almacenar "Hola" o almacenar "Hola Juan Ignacio" demandara dimensiones distintas.

## Tipos de Datos Primitivos en Java

### Enteros

Son espacios asignados para almacenar numeros enteros. El espacio ocupado por cada uno depende del tipo especifico:

- byte (1 byte, 8 bits): almacena numeros desde -128 hasta 127
- short (2 bytes): almacena numeros desde -32768 hasta 32767
- int (4 bytes): puede almacenar numeros muy grandes
- long (8 bytes): puede almacenar numeros extremadamente grandes

```java
byte edad = 25;
short cantidad = 1000;
int poblacion = 45000000;
long distancia = 9999999999L;
```

### Flotantes

Es una variable tambien numerica, pero que admite parte decimal, asi como tambien numeros negativos:

- float (4 bytes): almacena numeros grandes, con parte decimal
- double (8 bytes): almacena numeros muy grandes, con parte decimal (mayor precision)

```java
float precio = 19.99f;
double pi = 3.14159265359;
```

### Caracter

En Java, los caracteres no estan establecidos a partir del codigo ASCII, sino que emplean Unicode, almacenando cualquier caracter del codigo, asi como las distintas secuencias de escape (\n, \r, \t, etc.). Una variable tipo char ocupa 2 bytes.

```java
char letra = 'A';
char simbolo = '@';
char escape = '\n';
```

### Booleano

El tipo de dato booleano solo puede almacenar dos valores: true o false

```java
boolean activo = true;
boolean terminado = false;
```

## Colecciones

Una coleccion es un conjunto de elementos que cumplen con determinadas caracteristicas o parametros; los elementos almacenados tienen algo en comun.

### Que Coleccion Usar

En Java existen multiples tipos de colecciones, cada una con prestaciones para distintos objetivos. Para realizar una correcta seleccion, debemos preguntarnos:

- Necesito un orden estatico?
- Puedo reordenar los elementos?
- Hay elementos duplicados?
- Con que frecuencia agregaremos elementos?
- Cual va a ser el modo de acceso?

### Arrays

Es una estructura de almacenamiento de datos completamente basica. Permite manipular informacion de manera muy veloz, ya que su forma de organizacion replica el formato de un banco de memoria.

Podemos instanciar arreglos de distintos tipos de variables, incluso arreglos de objetos customizados. Una vez instanciado un arreglo, su tamano es fijo y no puede cambiar a lo largo del programa.

```java
int[] numeros = {10, 20, 30};
String[] dias = new String[7];

dias[0] = "Lunes";
dias[1] = "Martes";

System.out.println(numeros[0]); // Imprime: 10
System.out.println(numeros.length); // Imprime: 3
```

#### Para que sirve length

`length` indica cuantos elementos tiene el arreglo, sin necesidad de contarlos a mano. Si el arreglo pasa de 3 a 7 elementos, el codigo que usa `length` sigue funcionando sin cambios.

```java
int[] temperaturas = {20, 25, 30};

System.out.println("Dias registrados: " + temperaturas.length); // Imprime: 3
```

Como el primer indice es 0, el ultimo elemento esta siempre en la posicion `length - 1`.

#### No confundir length, length() y size()

Para pedir la cantidad de elementos, cada tipo usa un nombre distinto:

| Tipo | Como se escribe | Observacion |
|------|-----------------|-------------|
| Array | `temperaturas.length` | Sin parentesis: es un atributo |
| String | `nombre.length()` | Con parentesis: es un metodo |
| ArrayList | `notas.size()` | Se llama `size`, no `length` |

Un error comun es escribir `temperaturas.length()` o `notas.length`: ambos dan error de compilacion.

### List (Listas)

Se caracteriza por ser una secuencia de elementos dispuestos en un cierto orden. En una lista, el orden es dato, es decir, el orden es informacion importante que la lista tambien nos esta almacenando.

A diferencia del array, una lista es dinamica, es decir crece o decrece al agregar o sacar elementos.

### ArrayList

Similar a los arreglos, con la salvedad de que estos crecen de manera dinamica. Por su organizacion, se vuelve costosa la eliminacion de elementos.

```java
import java.util.ArrayList;

ArrayList<String> nombres = new ArrayList<>();
nombres.add("Ana");
nombres.add("Juan");
nombres.add("Maria");

System.out.println(nombres); // [Ana, Juan, Maria]
System.out.println(nombres.get(0)); // Ana
System.out.println(nombres.size()); // 3

nombres.remove(1); // Elimina "Juan"
```

### LinkedList

Al ser enlazada, los elementos guardan un vinculo con sus "vecinos", haciendo muy sencilla la eliminacion, pero complejo el recorrido de la misma.

```java
import java.util.LinkedList;

LinkedList<Integer> numeros = new LinkedList<>();
numeros.add(1);
numeros.addFirst(0);
numeros.addLast(2);
```

### Set (Conjuntos)

Esta coleccion esta pensada para lo que matematicamente se conoce como conjunto, lo cual agrega un detalle clave: no puede haber duplicados. A su vez, en este tipo de coleccion el orden deja de ser un detalle significativo.

### HashSet

Es la mas comunmente usada, e implica el almacenamiento de elementos a los cuales se les asocia un "hash". Este ultimo es basicamente un numero entero, que sirve de referencia para almacenar elementos en una suerte de "tabla".

```java
import java.util.HashSet;

HashSet<String> colores = new HashSet<>();
colores.add("Rojo");
colores.add("Verde");
colores.add("Rojo"); // No se agrega (duplicado)

System.out.println(colores); // Rojo y Verde (el orden no esta garantizado)
```

### TreeSet

Esta tecnica construye un arbol (tree) con los objetos que se van agregando al conjunto, teniendo un elemento "raiz", y nodos que se van desprendiendo como ramificaciones. Es facil de recorrer, pero costoso de mantener organizado.

### Map

Conjunto de objetos, con el detalle de que cada uno de estos valores tiene un objeto extra asociado. A los primeros se los llama "claves" o "keys", ya que nos permiten acceder a los segundos (valores).

El conjunto de claves corresponde tecnicamente a un Set, no puede haber duplicados. Un Map no es una Collection ya que esa interfaz le queda demasiado chica. Collection es unidimensional, mientras que un Map es bidimensional.

```java
import java.util.HashMap;

HashMap<String, Integer> edades = new HashMap<>();
edades.put("Ana", 25);
edades.put("Juan", 30);

System.out.println(edades.get("Ana")); // 25
```

## Estructuras de Control

Las estructuras de control nos permiten modificar el flujo de un programa, ante ciertas condiciones o variaciones.

Existen los siguientes tipos:
- Secuenciales
- Condicionales o selectivas
- Repetitivas o de iteracion

## Operadores

### Operadores Aritmeticos

```java
int a = 10, b = 3;

System.out.println(a + b);  // Suma: 13
System.out.println(a - b);  // Resta: 7
System.out.println(a * b);  // Multiplicacion: 30
System.out.println(a / b);  // Division entera: 3
System.out.println(a % b);  // Modulo (resto): 1
```

El operador + tambien concatena cadenas para la suma de String.

### Operadores Relacionales

```java
System.out.println(a > b);   // Mayor que: true
System.out.println(a < b);   // Menor que: false
System.out.println(a >= b);  // Mayor o igual que: true
System.out.println(a <= b);  // Menor o igual que: false
System.out.println(a == b);  // Igual que: false
System.out.println(a != b);  // Diferente que: true
```

### Operadores Condicionales (Logicos)

- && (AND): Verdadero si ambas condiciones son verdaderas
- || (OR): Verdadero si al menos una condicion es verdadera
- ! (NOT): Invierte el valor de una condicion

Tanto los operadores relacionales como los condicionales devuelven un valor booleano: true o false.

## Estructuras Secuenciales

Las instrucciones de un programa se ejecutan por defecto en orden secuencial. Esto significa que las instrucciones se ejecutan en secuencia, una despues de otra, en el orden en que aparecen escritas dentro del programa.

## Estructuras Condicionales

Se basan en comparaciones. Para comparaciones sencillas usamos if, donde establecemos una condicion para ser evaluada, y si la misma se cumple se efectua alguna accion.

### Bloque if-else

```java
if (condicion) {
    // instrucciones si la condicion es verdadera
} else {
    // instrucciones si la condicion es falsa
}
```

Opcionalmente, podemos declarar un bloque else para que se ejecuten otras acciones en caso de que no se cumpla la primera condicion.

Para secuencias mas complejas se pueden emplear multiples bloques de manera anidada:

```java
int hora = 15;

if (hora < 12) {
    System.out.println("Buenos dias");
} else if (hora < 19) {
    System.out.println("Buenas tardes");
} else {
    System.out.println("Buenas noches");
}
```

### Estructura Switch

Equivalente a usar if anidados. En ella se establecen multiples condiciones (de igualdad) y acciones a efectuarse ante cada una de ellas. Tambien es posible implementar una condicion por defecto (default), que se ejecutara si no se cumple ninguna de las condiciones previas.

```java
switch (expresion) {
    case valor1:
        // instrucciones
        break;
    case valor2:
        // instrucciones
        break;
    default:
        // instrucciones por defecto
}
```

Ejemplo practico:

```java
int opcion = 2;

switch (opcion) {
    case 1:
        System.out.println("Elegiste Pizza");
        break;
    case 2:
        System.out.println("Elegiste Hamburguesa");
        break;
    default:
        System.out.println("Opcion no valida");
}
```

El break es necesario para evitar que la ejecucion continue con los siguientes casos.

## Estructuras Repetitivas (Bucles)

Permiten reiterar las veces que el desarrollo lo amerite. Es sumamente importante evitar bucles infinitos indeseados. Asimismo, si la condicion no se cumple nunca, las instrucciones no se ejecutaran jamas. En casos complejos, tambien podemos anidar.

### Bucle while

El while se ejecuta mientras se cumpla la condicion, pudiendo no ejecutarse nunca, una o N veces.

```java
while (condicion) {
    // instrucciones
}
```

Ejemplo:

```java
int i = 1;
while (i <= 5) {
    System.out.println("While: " + i);
    i++;
}
```

### Bucle do-while

Funciona de manera similar al while pero por lo menos ejecuta una vez el bloque de instrucciones, ya que la condicion se evalua al final.

```java
do {
    // instrucciones
} while (condicion);
```

Ejemplo:

```java
int j = 1;
do {
    System.out.println("Do-While: " + j);
    j++;
} while (j <= 5);
```

### Bucle for

El objetivo del for es reiterar una cantidad fija de veces. Su estructura consta de:

- Una expresion inicial: se ejecuta una sola vez
- Una condicion de finalizacion: se evalua antes de ejecutar el bloque
- Un incremento/decremento: se ejecuta al final de cada iteracion

```java
for (expresionInicial; condicion; incremento) {
    // instrucciones
}
```

Ejemplo:

```java
for (int k = 1; k <= 5; k++) {
    System.out.println("For: " + k);
}
```

## La Clase Scanner

Como en otros lenguajes, el verbo "scan" se asocia a leer valores desde el teclado. Esto nos permitira el ingreso de datos, asociados a las variables que estudiamos con anterioridad.

Caracteristicas importantes:
- Scanner es una clase dentro del paquete java.util
- Permite trabajar con archivos
- Para emplearlo debemos crear un objeto, y luego cerrar el scanner

### Uso de Scanner

Crear el componente:

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);
```

Metodos para obtener distintos tipos de datos:

```java
Double numero1 = sc.nextDouble();     // Obtiene un Double
String cadena = sc.next();            // Obtiene un String (una palabra)
String linea = sc.nextLine();         // Obtiene una linea completa
int entero = sc.nextInt();            // Obtiene un entero
char caracter = sc.next().charAt(0);  // Obtiene un char
```

Cerrar el scanner al final del programa:

```java
sc.close();
```

## Ejemplo Integrador

Combinacion de entrada de datos con bucle y condicional:

```java
import java.util.Scanner;

public class EjemploIntegrador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        int cantidad = 0;

        do {
            System.out.print("Ingrese un numero (termina si supera 500): ");
            numero = sc.nextInt();
            cantidad++;
        } while (numero <= 500);

        System.out.println("Ingresaste " + cantidad + " numeros.");
        sc.close();
    }
}
```

Este ejemplo demuestra como:
- Leer datos del usuario repetidamente
- Usar un bucle do-while para garantizar al menos una iteracion
- Contar iteraciones con una variable contadora
- Terminar el bucle cuando se cumple una condicion
