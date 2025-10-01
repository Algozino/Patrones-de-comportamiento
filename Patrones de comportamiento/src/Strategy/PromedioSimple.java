package Strategy;

import java.util.List;

public class PromedioSimple implements CalculoNota {
    @Override
    public double calcular(List<Double> notas) {
        if (notas == null || notas.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double nota : notas) {
            sum += nota;
        }
        return sum / notas.size();
    }
}