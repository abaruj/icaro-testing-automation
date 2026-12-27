package Practica_10_Clase_Scanner;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.next();
        
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        
        System.out.print("Ingrese su altura (ej: 1,75): ");
        double altura = sc.nextDouble();
        
        System.out.print("¿Es estudiante? (true/false): ");
        boolean estudiante = sc.nextBoolean();
        
        System.out.println("\n--- Datos ingresados ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura + "m");
        System.out.println("¿Es estudiante?: " + estudiante);
        
        sc.close();
    }
}
