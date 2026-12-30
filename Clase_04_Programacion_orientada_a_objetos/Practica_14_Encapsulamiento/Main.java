package Practica_14_Encapsulamiento;

import Practica_12_Estudiante.Estudiante;

// DEMO: la idea es provocar los errores en vivo y leer juntos el mensaje
public class Main {
   public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante(1001, "María González", 8.5f);

        // DEMO: descomentar la línea del CASO 1, ver el error en rojo y volver a comentarla
        // CASO 1: Intentar acceder directamente al atributo (ESTO PRODUCE ERROR)
        // System.out.println(estudiante1.id);
        // Error de compilación: 'id' has private access in 'Estudiante'

        // CASO 2: Acceso correcto usando el getter público
        System.out.println("ID (usando getter): " + estudiante1.getId());

        // DEMO: cambiar getId() a private en Estudiante, ver los errores (acá y en la práctica 13)
        // y dejarlo como public otra vez
        // CASO 3: Si cambiamos getId() a private, obtendremos un error:
        // Error de compilación: 'getId()' has private access in 'Estudiante'

        // EXPLICACIÓN DEL ENCAPSULAMIENTO:
        System.out.println("\n===== IMPORTANCIA DEL ENCAPSULAMIENTO =====");
        System.out.println("1. Los atributos privados protegen los datos internos");
        System.out.println("2. Los getters/setters públicos permiten acceso controlado");
        System.out.println("3. Podemos agregar validaciones en los setters");

        // ===== TAREA: validar el promedio =====
        // Hoy el programa acepta un promedio de 10.5, y eso no debería pasar.
        // 1. Abrir Estudiante.java (práctica 12) y buscar el método setPromedio.
        // 2. Dentro del método, agregar un if: guardar el valor solo si está entre 0 y 10.
        //    Pista: se unen las dos condiciones con && (y).
        // 3. En el else, mostrar el mensaje "Promedio inválido".
        // 4. Ejecutar este Main: debe aparecer el mensaje y el promedio debe seguir en 8.5.
        // 5. Probar con 9.0f: ahora sí tiene que cambiar.
        estudiante1.setPromedio(10.5f);
        System.out.println("Promedio: " + estudiante1.getPromedio());
    }
}
