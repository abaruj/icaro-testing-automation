package Practica_11_Ingreso_numero_Condicional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Se declara fuera del bucle para poder usarlo en la condición del while
        int numero;
        // Contador: empieza en 0 y suma 1 por cada número ingresado
        int cantidad = 0;

        // do-while: primero pide el número y después evalúa la condición
        do {
            System.out.print("Ingrese un número (termina si supera 500): ");
            numero = sc.nextInt();
            cantidad++; // equivale a cantidad = cantidad + 1
        } while (numero <= 500); // se repite mientras el número sea 500 o menor

        // El total incluye el último número, el que superó 500
        System.out.println("Ingresaste " + cantidad + " números.");

        sc.close();
    }
}
