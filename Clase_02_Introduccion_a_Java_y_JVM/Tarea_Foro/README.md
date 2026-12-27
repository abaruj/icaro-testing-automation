# Tarea clase 2 - Foro: ejercicios de outputs y concatenado

Resolución de los ejercicios del foro de la clase 2. Todo el código va dentro del método `main` y cada output fue verificado ejecutando el código.

---

## Ejercicio 1: del código a la consola

### Paso 1: código de la profesora (output idéntico al enunciado)

```java
public class Presentacion {

    public static void main(String[] args) {

        System.out.println("Hola, mi nombre es " + "Aylen" + " " + "Baruj");

        System.out.println("Inicial del apellido: " + 'B');

        System.out.println("Soy profesora de " + "Testing Automation con Java");

        System.out.println("¿Tengo mascota? " + true);

        System.out.println("Mi perro se llama " + "Panchito");

        System.out.println("Panchito tiene " + (5 + 3) + " años, aproximadamente");

    }

}
```

```
Hola, mi nombre es Aylen Baruj
Inicial del apellido: B
Soy profesora de Testing Automation con Java
¿Tengo mascota? true
Mi perro se llama Panchito
Panchito tiene 8 años, aproximadamente
```

### Paso 2: versión con datos propios (ejemplo de entrega)

Datos de ejemplo: se reemplazan por los de cada persona. Los números van sin comillas y la suma entre paréntesis.

```java
public class Presentacion {

    public static void main(String[] args) {

        System.out.println("Hola, mi nombre es " + "Lucía" + " " + "Gómez");

        System.out.println("Inicial del apellido: " + 'G');

        System.out.println("Soy estudiante de " + "Testing Automation con Java");

        System.out.println("¿Tengo mascota? " + true);

        System.out.println("Mi gato se llama " + "Simba");

        System.out.println("Simba tiene " + (2 + 1) + " años, aproximadamente");

    }

}
```

```
Hola, mi nombre es Lucía Gómez
Inicial del apellido: G
Soy estudiante de Testing Automation con Java
¿Tengo mascota? true
Mi gato se llama Simba
Simba tiene 3 años, aproximadamente
```

> Variante sin mascota: usar `false` en la cuarta línea y reemplazar las dos últimas por otro dato, por ejemplo `System.out.println("Mi comida favorita es " + "la pizza");`.

---

## Ejercicio 2: del output al código

**a.**
```java
System.out.println("Hola, me llamo Martina");
```
```
Hola, me llamo Martina
```

**b.**
```java
System.out.println("Nací en Córdoba");
System.out.println("Mi signo es Escorpio");
```
```
Nací en Córdoba
Mi signo es Escorpio
```

**c.**
```java
System.out.println("Tengo " + 2 + " mascotas");
```
```
Tengo 2 mascotas
```

**d.**
```java
System.out.println("Mi gata se llama " + "Mora" + " y tiene " + 5 + " años");
```
```
Mi gata se llama Mora y tiene 5 años
```

**e.**
```java
System.out.println("Nombre: " + "Martina");
System.out.println("Inicial: " + 'M');
System.out.println("Tiene mascota: " + true);
```
```
Nombre: Martina
Inicial: M
Tiene mascota: true
```

**f.**
```java
System.out.println("Mido " + 1.65 + " metros");
```
```
Mido 1.65 metros
```

**g.**
```java
System.out.println("Mi mamá tiene " + (50 + 6) + " años");
```
```
Mi mamá tiene 56 años
```

**h. (Desafío)** La suma va entre paréntesis y el texto `(20 + 8)` va entre comillas para que se vea tal cual.
```java
System.out.println("Edad: " + (20 + 8) + " (20 + 8)");
```
```
Edad: 28 (20 + 8)
```

**i. (Desafío)**
```java
System.out.println("Tengo " + 2 + " gatos y " + 1 + " perro: " + (2 + 1) + " mascotas");
```
```
Tengo 2 gatos y 1 perro: 3 mascotas
```

---

## Ejercicio 3: adivinar el output

| # | Código | Output esperado | Output real | Explicación |
|---|--------|-----------------|-------------|-------------|
| 1 | `"Trabajo de" + "QA" + "trainee"` | `Trabajo deQAtrainee` | `Trabajo deQAtrainee` | No hay espacios entre las partes: Java no los agrega solo. |
| 2a | `10 + 5` | `15` | `15` | Dos números: suma. |
| 2b | `"10" + "5"` | `105` | `105` | Son textos: se unen. |
| 2c | `"10" + 5` | `105` | `105` | Hay un texto: el 5 se concatena. |
| 3a | `"Tengo " + 1 + 2 + " hermanos"` | `Tengo 12 hermanos` | `Tengo 12 hermanos` | Desde el primer texto concatena: une el 1 y después el 2. |
| 3b | `"Tengo " + (1 + 2) + " hermanos"` | `Tengo 3 hermanos` | `Tengo 3 hermanos` | **Es la que cuenta bien**: el paréntesis suma primero. |
| 4 | `1 + 2 + "3" + 4 + 5` | `3345` | `3345` | `1 + 2` suma y da 3; luego `3 + "3"` concatena (`"33"`), y después se agregan 4 y 5 como texto. |
| 5 | `"Precio del café: $" + 2.50` | `Precio del café: $2.5` | `Precio del café: $2.5` | Un número decimal no conserva el cero final: Java muestra `2.5`. |

### Ítem 6: ¿cuál compila?

Solo compila la última línea:

```java
System.out.println("Inicial: " + 'L');
```
Output: `Inicial: L`

Por qué fallan las demás:

| Línea | Error | Motivo |
|-------|-------|--------|
| `System.out.println("Soy " + "Martina" ", tengo " + 28 + " años");` | `')' or ',' expected` | Falta el `+` entre `"Martina"` y `", tengo "`. |
| `System.out.println("Signo: " + 'Leo');` | `unclosed character literal` | Las comillas simples admiten un solo carácter; `'Leo'` tiene tres. Para un texto se usan comillas dobles: `"Leo"`. |
| `system.out.println("Ciudad: Córdoba");` | `package system does not exist` | Java distingue mayúsculas: es `System`, con S mayúscula. |
| `System.out.println("Comida favorita: " + pizza);` | `cannot find symbol` | `pizza` sin comillas es un nombre de variable que no existe; el texto debe ir entre comillas: `"pizza"`. |
