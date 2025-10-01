package TemplateMethod;

public class ReporteCurso extends ReporteAcademico {
    @Override
    protected void generarContenido() {
        System.out.println("Contenido: Desempeño del curso 'Diseño de Sistemas'");
        System.out.println("- Alumnos inscritos: 35");
        System.out.println("- Promedio general: 8.5/10");
        System.out.println("- Tasa de aprobación: 92%");
    }
}
