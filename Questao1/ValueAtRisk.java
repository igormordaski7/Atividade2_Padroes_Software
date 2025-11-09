/* DECISÃO DE DESIGN:
Cada implementação concreta de AlgoritmoRisco representa uma estratégia diferente.
Os cálculos são simulados com mensagens de texto. */

public class ValueAtRisk implements AlgoritmoRisco{

    @Override
    public void calcular() {
        System.out.println("Calculando Value at Risk (VaR)...");
    }
}
