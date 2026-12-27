package Practica_07_Operadores;

public class Main {
    public static void main(String[] args) {
        int a = 10, b = 3;

        System.out.println("a = " + a + "   b = " + b);
        System.out.println();

        //ARITMETICOS
        System.out.println("===== OPERADORES ARITMETICOS =====");
        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (a / b));
        System.out.println("Módulo: " + (a % b));
        System.out.println();

        //RELACIONALES
        System.out.println("===== OPERADORES RELACIONALES =====");
        System.out.println("¿a es mayor que b?: " + (a > b));
        System.out.println("¿a es par?: " + (a % 2 == 0));
        System.out.println("¿A == B?: " + (a == b));
        System.out.println("¿A != B?: " + (a != b));
        System.out.println();

        //LOGICOS
        System.out.println("===== OPERADORES LOGICOS =====");

        boolean esMayorQue0 = a > 0;
        boolean esMenorQue100 = a < 100;
        boolean esIgualAB = a == b;

        System.out.println("esMayorQue0 = " + esMayorQue0);
        System.out.println("esMenorQue100 = " + esMenorQue100);
        System.out.println("esIgualAB = " + esIgualAB);
        System.out.println();

        // && (Y): las dos condiciones deben ser verdaderas
        System.out.println("--- && (Y) ---");
        System.out.println("esMayorQue0 && esMenorQue100: " + (esMayorQue0 && esMenorQue100));   // true  && true  -> true
        System.out.println("esMayorQue0 && esIgualAB: " + (esMayorQue0 && esIgualAB));           // true  && false -> false
        System.out.println();

        // || (O): alcanza con que una sea verdadera
        System.out.println("--- || (O) ---");
        System.out.println("esMayorQue0 || esIgualAB: " + (esMayorQue0 || esIgualAB));           // true  || false -> true
        System.out.println();

        // ! (NO): invierte el valor
        System.out.println("--- ! (NO) ---");
        System.out.println("!esIgualAB: " + !esIgualAB);                                          // !false -> true
    }
}
