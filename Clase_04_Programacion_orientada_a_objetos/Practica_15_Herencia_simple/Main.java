package Practica_15_Herencia_simple;

// DEMO: recorrer en este orden: Persona, Alumno, Profesor, NoDocente y por último este Main
// GUÍA PASO A PASO de esta práctica:
// https://github.com/abaruj/icaro-testing-automation/blob/main/Clase_04_Programacion_orientada_a_objetos/Practica_15_Herencia_simple/README.md
// PASO 5: este es el único archivo de la práctica que se ejecuta.
public class Main {
    public static void main(String[] args) {
        // Se crea el alumno y se le cargan materias
        Alumno alumno1=new Alumno("Juan", "Perez", "A-2024-001");
        alumno1.agregarMateria("Matemática");
        alumno1.agregarMateria("Programación");


        // El alumno ya creado se asigna al profesor
        Profesor profesor1=new Profesor("Ana ", "Martinez");
        profesor1.agregarAlumno(alumno1);

        // Se crea el no docente con nombre, apellido y área
        NoDocente noDocente1=new NoDocente("Carlos ", "Lopez", "Administración");

        //Mostrar informacion
        // getNombre() no está escrito en Alumno: se hereda de Persona
        System.out.println("=========ALUMNO==========");
        System.out.println("Nombre: " + alumno1.getNombre());
        System.out.println("Matricula: " + alumno1.getMatricula());

        //Profesor
        System.out.println("==========PROFESOR==============");
        // El espacio entre nombre y apellido viene del que tiene "Ana " al final
        System.out.println("Nombre: " + profesor1.getNombre()+ "" + profesor1.getApellido());
        // size() cuenta cuántos elementos tiene la lista
        System.out.println("Cantidad de alumnos: " + profesor1.getAlumnos().size());

        //NoDocente
        System.out.println("========NO DOCENTE=============");
        System.out.println("Nombre " + noDocente1.getNombre() + "" + noDocente1.getApellido());
        System.out.println("Area: " + noDocente1.getArea());
    }
}
