package Practica_09_Bucles;


public class Main {
    public static void main(String[] args) {
        // Bucle while
        int i = 1;
        while (i <= 5) {
            System.out.println("While: " + i);
            i++;
        }
        
        // Bucle do-while
        int j = 1;
        do {
            System.out.println("Do-While: " + j);
            j++;
        } while (j <= 5);
        
        // Bucle for
        for (int k = 1; k <= 5; k++) {
            System.out.println("For: " + k);
        }
    }
}
