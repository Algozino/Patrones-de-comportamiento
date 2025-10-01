package Strategy;

import java.util.List;

public class ExamenExtra implements CalculoNota {
    @Override
    public double calcular(List<Double> notas) {
        if (notas == null || notas.isEmpty()) {
            return 0.0;
        }
        // Se asume que la última nota es el examen extra que suma 1.5 puntos a la base.
        double base = notas.get(0);
        double extra = notas.size() > 1 ? notas.get(1) : 0;
        return Math.min(10.0, base + extra * 1.5); // La nota no puede superar 10
    }
}
