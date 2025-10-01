package Visitor;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Alumno> alumnos = Arrays.asList(
                new AlumnoRegular("Juancito"),
                new AlumnoBecado("Pedrito"),
                new AlumnoRegular("Carlita")
        );

        // Creamos un visitor que sabe cómo aplicar becas.
        Visitor visitorDeBecas = new AplicarBeca();

        System.out.println("----------------------- Aplicando beneficios con el Visitor -----------------------");

        // Cada alumno acepta al visitante, permitiendo que la operación se ejecute.
        for (Alumno alumno : alumnos) {
            alumno.aceptar(visitorDeBecas);
            System.out.println("--------------------------------------------------------------------------------");
        }
    }
}
