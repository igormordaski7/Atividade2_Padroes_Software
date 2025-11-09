/* DECISÃO DE DESIGN:
O padrão State foi escolhido porque o sistema da usina nuclear precisa gerenciar estados complexos e suas transições.
Cada estado encapsula suas próprias regras e condições, evitando grandes estruturas condicionais (if-else).
O Contexto (UsinaNuclear) delega a lógica de comportamento para o estado atual, facilitando a manutenção e a extensibilidade.
Essa abordagem também segue o princípio aberto/fechado (O do SOLID). */

public class Main {

    public static void main(String[] args) {
        UsinaNuclear usina = new UsinaNuclear();

       System.out.println("Estado inicial: " + usina.getEstado());

        usina.setTemperatura(350);
        usina.verificar();

        usina.setTemperatura(410);
        usina.verificar();

        usina.setResfriamentoFalhou(true);
        usina.verificar();

        // Ativar modo manutenção
        usina.ativarModoManutencao();
        usina.setTemperatura(500);
        usina.verificar(); 

        // Desativar modo manutenção
        usina.desativarModoManutencao();
        usina.verificar();

    }

    /* JUSTIFICATIVA:
     O padrão STATE foi escolhido porque o sistema precisa lidar com diversos estados e regras de transição complexas.
     Cada estado encapsula suas próprias condições, evitando grandes blocos condicionais e melhorando a legibilidade.
     A adição do modo "MANUTENÇÃO" demonstra a flexibilidade do padrão, permitindo substituir temporariamente os estados normais
     sem quebrar a estrutura do sistema, respeitando o princípio aberto/fechado (O) e o de responsabilidade única (S) do SOLID. */
}
