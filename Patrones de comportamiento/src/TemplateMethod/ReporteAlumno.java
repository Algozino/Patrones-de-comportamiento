package TemplateMethod;

public class ReporteAlumno extends ReporteAcademico {
    @Override
    protected void generarContenido() {
        System.out.println("Contenido: Desempeño del alumno Juancito");
        System.out.println("- Cursos inscritos: 4");
        System.out.println("- Promedio ponderado: 9.1/10");
        System.out.println("- Asistencia: 98%");
    }
}