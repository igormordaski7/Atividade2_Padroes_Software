/* DECISÃO DE DESIGN:
O Contexto mantém uma referência a uma estratégia (algoritmo) e delega o cálculo para ela.
Isso permite mudar o comportamento do sistema sem alterar sua estrutura. */

public class ContextoRisco {

    private AlgoritmoRisco algoritmo;

    public void setAlgoritmo(AlgoritmoRisco algoritmo) {
        this.algoritmo = algoritmo;
    }

    public void executarCalculo() {
        if (algoritmo != null)
            algoritmo.calcular();
    }
}
