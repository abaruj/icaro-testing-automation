public class TipoDeDatos {
    public static void main(String[] args) {
        // Esta línea la usamos siempre, palabra por palabra:
        // public         -> es visible desde cualquier lugar; la JVM necesita poder llamarla
        // static         -> pertenece a la clase, se puede ejecutar sin crear un objeto
        // void           -> no devuelve ningún valor
        // main           -> nombre del método; la JVM empieza a ejecutar por acá
        // String[] args  -> arreglo de textos con los argumentos que se pasan al ejecutar

        // Java es tipado: siempre decimos qué tipo de dato guarda la variable.
        // En JavaScript, que no es tipado, sería: let x = 6;

        int numero = 6;   // tipo, nombre y valor. El = asigna el valor
//---------------------------
        // Declaración: creo la variable, todavía sin valor
        int numero2 = 25;
        int i;            // por convención, i se usa para contadores

        // Inicialización: le doy su primer valor
        i = 0;            // declarar y asignar en dos líneas también vale

        // Si uso una variable que no declaré, Java da error al compilar.
        // Si declaro una variable y no la uso, IntelliJ la pinta de gris.
//----------------------------
        // Tipos de datos primitivos
         // (int ya lo vimos arriba: numero, numero2 e i)
        double decimal = 5.0;
        boolean condicion = true;
        float decimal2 = 5.6f;   // los float llevan una f al final
        char sexo = 'F';         // char va con comillas simples

        // Tipos de datos referenciados
        // (empiezan con mayúscula y guardan una referencia a un objeto)
        String nombre = "Aylu";              // texto: va con comillas dobles
        String vacio = null;                 // null: la variable no apunta a ningún objeto
        //arrays//
        int[] notas = {7, 9, 10};            // arreglo de enteros
        String[] dias = {"Lunes", "Martes"}; // arreglo de textos
        Integer edad = 30;                   // versión objeto de int
        StringBuilder texto = new StringBuilder(); // objeto creado con new

    }
}