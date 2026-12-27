package Practica_06_Almacenamiento_fijo_dinamico;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Array (tamaño fijo)
        int[] temperaturas = {20, 25, 30};
        
        // ArrayList (tamaño dinámico)
        ArrayList<Integer> notas = new ArrayList<>();
        
        notas.add(7);
        notas.add(8);
        notas.add(9);
        
        System.out.println("Temp[0] = " + temperaturas[0]);
        System.out.println("Notas: " + notas);
    }
}
