/* DECISÃO DE DESIGN:
Esta é a interface legada que não pode ser modificada.
Ela trabalha com HashMap e tipos genéricos, o que torna sua integração difícil. */

import java.util.HashMap;

public class SistemaBancarioLegado {

    public void processarTransacao(HashMap<String, Object> parametros) {
        System.out.println("Processando no sistema legado: " + parametros);
    }
}
