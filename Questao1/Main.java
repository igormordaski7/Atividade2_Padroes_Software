/*
DECISÃO DE DESIGN:
O padrão Strategy foi escolhido porque o sistema precisa executar diferentes
algoritmos de risco que podem ser trocados em tempo de execução.
A interface `AlgoritmoRisco` define o contrato comum entre todos os algoritmos.
As classes concretas implementam diferentes estratégias de cálculo.
O `ContextoRisco` isola a escolha do algoritmo do restante do sistema,
permitindo flexibilidade e aderência ao princípio Open/Closed do SOLID.
*/

public class Main {

    public static void main(String[] args) {
        ContextoRisco contexto = new ContextoRisco();

        contexto.setAlgoritmo(new ValueAtRisk());
        contexto.executarCalculo();

        contexto.setAlgoritmo(new ExpectedShortfall());
        contexto.executarCalculo();

        contexto.setAlgoritmo(new StressTesting());
        contexto.executarCalculo();
    }
}

/* Justificativa:
O padrão Strategy foi escolhido porque ele permite trocar dinamicamente 
o algoritmo de cálculo de risco (VaR, Expected Shortfall, Stress Testing)
sem alterar o código do sistema. Isso facilita a manutenção, promove o uso
de interfaces e segue o princípio Open/Closed do SOLID.*/