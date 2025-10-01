package Iterator;

public class Main {
    public static void main(String[] args) {
        // Creamos un alumno
        Alumno alumno = new Alumno("Carlitos");

        // Le agregamos algunos cursos
        alumno.agregarCurso(new Curso("Programación Orientada a Objetos", 2));
        alumno.agregarCurso(new Curso("Bases de Datos", 3));
        alumno.agregarCurso(new Curso("Sistemas Operativos", 2));

        // Le pedimos al alumno su iterador de cursos
        CursoIterator iterador = alumno.crearIterator();

        // Usamos el iterador para recorrer la lista
        System.out.println("Cursos de " + alumno.getNombre() + ":");
        while (iterador.hasNext()) {
            Curso curso = iterador.next();
            System.out.println("- Nombre: " + curso.getNombre() + " - Año: " + curso.getAño());
        }
    }
}