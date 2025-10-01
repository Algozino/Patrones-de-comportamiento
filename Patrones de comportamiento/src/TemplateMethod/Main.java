package TemplateMethod;

public class Main {
    public static void main(String[] args) {
        System.out.println("Generando Reporte de Curso:");
        ReporteAcademico reporteCurso = new ReporteCurso();
        reporteCurso.generarReporte();
        System.out.println();

        System.out.println("Generando Reporte de Alumno:");
        ReporteAcademico reporteAlumno = new ReporteAlumno();
        reporteAlumno.generarReporte();
        System.out.println();
    }
}