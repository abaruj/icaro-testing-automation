package Tarea_Foro.Ejercicio_2;

public class Main {

    public static void main(String[] args) {

        // a. Una sola línea: un texto entre comillas dobles.
        System.out.println("Hola, me llamo Martina");

        // b. Dos líneas de salida, por lo tanto dos println.
        System.out.println("Nací en Córdoba");
        System.out.println("Mi signo es Escorpio");

        // c. El 2 va sin comillas: es un número, y el + lo une al texto.
        System.out.println("Tengo " + 2 + " mascotas");

        // d. "Mora" va como texto separado y el 5 sin comillas; los espacios van dentro de los textos.
        System.out.println("Mi gata se llama " + "Mora" + " y tiene " + 5 + " años");

        // e. Tres println. 'M' es un char (comillas simples) y true es un boolean (sin comillas).
        System.out.println("Nombre: " + "Martina");
        System.out.println("Inicial: " + 'M');
        System.out.println("Tiene mascota: " + true);

        // f. 1.65 es un número decimal: va sin comillas y con punto.
        System.out.println("Mido " + 1.65 + " metros");

        // g. El paréntesis suma primero: (50 + 6) = 56. Sin paréntesis uniría 5 y 6 como "506".
        System.out.println("Mi mamá tiene " + (50 + 6) + " años");

        // h. (desafío) (20 + 8) se resuelve primero y da 28. El texto " (20 + 8)" va entre comillas,
        //    por eso se muestra tal cual y no se calcula.
        System.out.println("Edad: " + (20 + 8) + " (20 + 8)");

        // i. (desafío) 2 y 1 van sin comillas; (2 + 1) entre paréntesis suma y da 3.
        System.out.println("Tengo " + 2 + " gatos y " + 1 + " perro: " + (2 + 1) + " mascotas");

    }

}
