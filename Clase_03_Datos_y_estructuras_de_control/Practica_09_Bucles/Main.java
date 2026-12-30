package Practica_09_Bucles;


public class Main {
    public static void main(String[] args) {
        // Bucle while: primero evalúa la condición y después ejecuta.
        // Acá: imprimo del 1 al 5. Si la condición fuera falsa desde el inicio, no entra nunca.
        int i = 1;                      // contador, arranca en 1
        while (i <= 5) {                // mientras i sea menor o igual a 5, repite
            System.out.println("While: " + i);
            i++;                        // sumo 1 a i - iterator; sin esto sería un bucle infinito
        }

        // Bucle do-while: primero ejecuta y después evalúa la condición.
        // Acá: mismo conteo del 1 al 5, pero el bloque se ejecuta al menos una vez.
        int j = 1;                      // contador, arranca en 1
        do {
            System.out.println("Do-While: " + j);
            j++;                        // sumo 1 a j
        } while (j <= 5);               // recién acá chequea si repite (lleva ; al final)

        // Bucle for: junta inicio, condición y avance en una sola línea.
        // Acá: mismo conteo del 1 al 5, con el contador k declarado dentro del for.
        // for (inicio; condición; avance) - bucle determinado
        for (int k = 1; k <= 5; k++) {
            System.out.println("For: " + k);
        }

        // ¡ADVERTENCIA! BUCLE INFINITO: este ejemplo está comentado a propósito.
        // Si se descomenta, el programa no termina nunca: hay que detenerlo con el botón rojo Stop de IntelliJ.
        // Es infinito porque falta el avance (m++): m queda siempre en 1 y m <= 3 nunca deja de cumplirse.
        // for (int m = 1; m <= 3; ) {
        //     System.out.println("For infinito: " + m);
        // }
    }
}
