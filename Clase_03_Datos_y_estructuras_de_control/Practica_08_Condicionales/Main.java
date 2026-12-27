package Practica_08_Condicionales;


public class Main {
    public static void main(String[] args) {
        // Ejemplo con if-else
        int hora = 22;
        
        if (hora <= 12) {
            System.out.println("Buenos días");
        } else if (hora < 19) {
            System.out.println("Buenas tardes");
        } else {
            System.out.println("Buenas noches");
        }
        
        // Ejemplo con switch
        int opcion = 3;
        switch (opcion) {
            case 1: System.out.println("Elegiste Pizza"); break;
            case 2: System.out.println("Elegiste Hamburguesa"); break;
            default: System.out.println("Opción no válida");
        }
    }
}
