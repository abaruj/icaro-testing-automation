package Practica_11_Ingreso_numero_Condicional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numero;
        int cantidad = 0;
        
        do {
            System.out.print("Ingrese un número (termina si supera 500): ");
            numero = sc.nextInt();
            cantidad++;
        } while (numero <= 500);
        
        System.out.println("Ingresaste " + cantidad + " números.");
        
        sc.close();
    }
}
