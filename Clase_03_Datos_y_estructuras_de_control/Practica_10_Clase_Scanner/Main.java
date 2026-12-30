package Practica_10_Clase_Scanner;
// Scanner no viene incluido por defecto: hay que importarlo
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // System.in indica que se va a leer lo que se escriba en la consola
        Scanner sc = new Scanner(System.in);

        // print (sin "ln") deja el cursor en la misma línea, para responder al lado de la pregunta
        System.out.print("Ingrese su nombre: ");
        // next() lee una sola palabra; para leer la línea completa se usa nextLine()
        String nombre = sc.next();

        // Cada tipo de dato tiene su método de lectura
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        // Acepta las dos formas (1,75 y 1.75), sin importar la configuración regional del equipo.
        // Paso a paso: sc.next() lee el dato como texto, replace cambia la coma por punto
        // y Double.parseDouble convierte ese texto en número.
        System.out.print("Ingrese su altura (ej: 1.75): ");
        double altura = Double.parseDouble(sc.next().replace(",", "."));

        // La forma simple sería esta, pero el separador que acepta (coma o punto)
        // depende de la configuración regional del equipo:
        //double altura = sc.nextDouble();

        // Solo acepta true o false; cualquier otro texto produce un error
        System.out.print("¿Es estudiante? (true/false): ");
        boolean estudiante = sc.nextBoolean();

        // "\n" agrega un salto de línea antes del título
        System.out.println("\n--- Datos ingresados ---");
        // El operador + une (concatena) el texto con el valor de la variable
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Altura: " + altura + "m");
        System.out.println("¿Es estudiante?: " + estudiante);

        // Se cierra el Scanner cuando ya no se va a leer nada más
        sc.close();
    }
}
