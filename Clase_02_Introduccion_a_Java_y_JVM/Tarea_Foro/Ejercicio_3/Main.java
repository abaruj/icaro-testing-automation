package Tarea_Foro.Ejercicio_3;

public class Main {

    public static void main(String[] args) {

        // 1. Esperado: Trabajo deQAtrainee
        // Java no agrega espacios por su cuenta: solo une lo que está entre comillas.
        // Como "Trabajo de", "QA" y "trainee" no tienen espacios entre sí, quedan pegados.
        System.out.println("Trabajo de" + "QA" + "trainee");

        // 2. Esperado: 15 / 105 / 105
        // 10 + 5: dos números, por lo tanto suma -> 15
        System.out.println(10 + 5);
        // "10" + "5": son dos textos (van entre comillas), por lo tanto los une -> 105
        System.out.println("10" + "5");
        // "10" + 5: hay un texto, así que el 5 se convierte en texto y se une -> 105
        System.out.println("10" + 5);

        // 3. Esperado: Tengo 12 hermanos / Tengo 3 hermanos (la segunda cuenta bien)
        // Desde el primer texto, todo lo que sigue se concatena: "Tengo " + 1 -> "Tengo 1",
        // luego + 2 -> "Tengo 12", luego + " hermanos". No hay suma.
        System.out.println("Tengo " + 1 + 2 + " hermanos");
        // El paréntesis se resuelve primero: (1 + 2) = 3, y recién después se concatena.
        System.out.println("Tengo " + (1 + 2) + " hermanos");

        // 4. Esperado: 3345
        // Se resuelve de izquierda a derecha, de a un paso:
        //   1 + 2       -> 3        (dos números: suma)
        //   3 + "3"     -> "33"     (aparece el primer texto: concatena)
        //   "33" + 4    -> "334"
        //   "334" + 5   -> "3345"
        System.out.println(1 + 2 + "3" + 4 + 5);

        // 5. Esperado: Precio del café: $2.5
        // 2.50 es un número decimal, no un texto: Java no guarda el cero final y muestra 2.5.
        // Para ver "2.50" habría que escribirlo como texto: "2.50".
        System.out.println("Precio del café: $" + 2.50);

        // 6. Solo compila la última línea. Las otras no compilan:
        // System.out.println("Soy " + "Martina" ", tengo " + 28 + " años");   // falta el + entre "Martina" y ", tengo "
        // System.out.println("Signo: " + 'Leo');                              // char admite un solo carácter; para un texto, "Leo"
        // system.out.println("Ciudad: Córdoba");                              // Java distingue mayúsculas: es System, con S mayúscula
        // System.out.println("Comida favorita: " + pizza);                    // pizza sin comillas es una variable inexistente; el texto va "pizza"
        // Compila: 'L' es un solo carácter entre comillas simples.
        System.out.println("Inicial: " + 'L');

    }

}
