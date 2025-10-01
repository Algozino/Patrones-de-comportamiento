package Visitor;

public class AplicarBeca implements Visitor {

    @Override
    public void visitar(AlumnoRegular alumno) {
        // Lógica específica para alumnos regulares.
        System.out.println("Calculando beneficios para el alumno regular: " + alumno.getNombre());
        System.out.println("-> Se aplica un descuento del 5% en materiales de estudio.");
    }

    @Override
    public void visitar(AlumnoBecado alumno) {
        // Lógica específica para alumnos becados.
        System.out.println("Calculando beneficios para el alumno becado: " + alumno.getNombre());
        System.out.println("-> Se aplica un descuento del 50% en la matrícula y acceso a tutorías especiales.");
    }
}
