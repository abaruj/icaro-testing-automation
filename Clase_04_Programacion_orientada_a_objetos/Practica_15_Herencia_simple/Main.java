package Practica_15_Herencia_simple;


public class Main {
    public static void main(String[] args) {
        Alumno alumno1=new Alumno("Juan", "Perez", "A-2024-001");
        alumno1.agregarMateria("Matemática");
        alumno1.agregarMateria("Programación");


        Profesor profesor1=new Profesor("Ana ", "Martinez");
        profesor1.agregarAlumno(alumno1);

        NoDocente noDocente1=new NoDocente("Carlos ", "Lopez", "Administración");

        //Mostrar informacion
        System.out.println("=========ALUMNO==========");
        System.out.println("Nombre: " + alumno1.getNombre());
        System.out.println("Matricula: " + alumno1.getMatricula());

        //Profesor
        System.out.println("==========PROFESOR==============");
        System.out.println("Nombre: " + profesor1.getNombre()+ "" + profesor1.getApellido());
        System.out.println("Cantidad de alumnos: " + profesor1.getAlumnos().size());

        //NoDocente
        System.out.println("========NO DOCENTE=============");
        System.out.println("Nombre " + noDocente1.getNombre() + "" + noDocente1.getApellido());
        System.out.println("Area: " + noDocente1.getArea());
    }
}
