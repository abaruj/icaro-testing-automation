package Practica_07_Operadores;

public class Main {
    public static void main(String[] args) {
        int a = 10, b = 3;
        
        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (a / b));
        System.out.println("Resto: " + (a % b));
        
        System.out.println("¿a es mayor que b?: " + (a > b));
        System.out.println("¿a es par?: " + (a % 2 == 0));
    }
}
