/* DECISÃO DE DESIGN:
A interface moderna `ProcessadorTransacoes` representa a nova API.
O sistema legado possui uma interface incompatível (`SistemaBancarioLegado`).
Foi criado um adaptador (`AdaptadorSistemaBancario`) que converte as chamadas modernas
para o formato esperado pelo sistema legado, promovendo a compatibilidade. */

public class Questao2 {

    public static void main(String[] args) {
        SistemaBancarioLegado legado = new SistemaBancarioLegado();
        ProcessadorTransacoes processador = new AdaptadorSistemaBancario(legado);

        processador.autorizar("1234-8745-7895", 250.00, "BRL");
    }
}

/* Justificativa:
 O padrão Adapter foi escolhido porque ele permite integrar a interface moderna
 com o sistema legado sem modificar o código existente.
 Ele converte os formatos de dados e mantém o sistema coeso, seguindo o princípio
 da substituição de Liskov e da inversão de dependência. */
