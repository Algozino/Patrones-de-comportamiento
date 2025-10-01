package Observer;

public class Main {
    public static void main(String[] args) {
        // Se crea el Sujeto (el curso).
        Curso poo = new Curso("Programación Orientada a Objetos");

        // Se crean los Observadores (los alumnos).
        Alumno alumnoJuan = new Alumno("Juancito");
        Alumno alumnoPedro = new Alumno("Pedrito");

        // Los observadores se suscriben al sujeto.
        poo.addObserver(alumnoJuan);
        poo.addObserver(alumnoPedro);

        // El sujeto cambia de estado y notifica a los observadores.
        poo.publicarNuevoAviso("El examen parcial se ha reprogramado para el viernes.");

        // Prueba de darse de baja
        poo.removeObserver(alumnoPedro);

        poo.publicarNuevoAviso("Se han publicado las notas de la práctica 1.");
    }
}