package Strategy;

import java.util.List;

public class Alumno {
    private String nombre;
    private List<Double> notas;
    private CalculoNota estrategiaCalculo;

    public Alumno(String nombre, List<Double> notas, CalculoNota estrategia) {
        this.nombre = nombre;
        this.notas = notas;
        this.estrategiaCalculo = estrategia;
    }

    public void setEstrategiaCalculo(CalculoNota estrategiaCalculo) {
        this.estrategiaCalculo = estrategiaCalculo;
    }

    public double calcularNotaFinal() {
        return estrategiaCalculo.calcular(this.notas);
    }

    public String getNombre() {
        return nombre;
    }
}
