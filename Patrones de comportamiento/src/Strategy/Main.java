package Strategy;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Demostración del Patrón Strategy ---");

        List<Double> notasAlumno = Arrays.asList(8.0, 7.5, 9.0);

        // El alumno inicia con una estrategia de promedio simple
        Alumno alumno = new Alumno("Juancito", notasAlumno, new PromedioSimple());
        System.out.println("Nota final para " + alumno.getNombre() + " (Promedio Simple): " + alumno.calcularNotaFinal());

        // Se cambia la estrategia a promedio ponderado
        alumno.setEstrategiaCalculo(new PromedioPonderado());
        System.out.println("Nota final para " + alumno.getNombre() + " (Promedio Ponderado): " + alumno.calcularNotaFinal());

        // Se cambia la estrategia a una con examen extra
        List<Double> notasConExtra = Arrays.asList(7.0, 1.5); // 7 de base, 1.5 en el extra
        alumno.setEstrategiaCalculo(new ExamenExtra());
        System.out.println("Nota final para " + alumno.getNombre() + " (con Examen Extra): " + alumno.calcularNotaFinal());
        System.out.println();
    }
}