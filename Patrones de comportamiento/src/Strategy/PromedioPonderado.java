package Strategy;

import java.util.List;

public class PromedioPonderado implements CalculoNota {
    @Override
    public double calcular(List<Double> notas) {
        // Aquí se asumen ponderaciones fijas para 3 notas: 30%, 30%, 40%.
        if (notas == null || notas.size() < 3) {
            return 0.0; // No se puede aplicar si no hay suficientes notas
        }
        return notas.get(0) * 0.3 + notas.get(1) * 0.3 + notas.get(2) * 0.4;
    }
}
