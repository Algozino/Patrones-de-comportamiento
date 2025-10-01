package TemplateMethod;

import java.time.LocalDate;

public abstract class ReporteAcademico {

    public final void generarReporte() {
        generarEncabezado();
        generarContenido();
        generarPie();
    }

    // Pasos comunes implementados en la clase base
    private void generarEncabezado() {
        System.out.println("------------------------------------------");
        System.out.println("Encabezado del Reporte Académico");
        System.out.println("Institución: Facultad de Ciencias");
        System.out.println("Fecha: " + LocalDate.now());
        System.out.println("------------------------------------------");
    }

    private void generarPie() {
        System.out.println("------------------------------------------");
        System.out.println("-- Fin del Reporte --");
        System.out.println("------------------------------------------");
    }

    protected abstract void generarContenido();
}
