/* DECISÃO DE DESIGN:
O adaptador implementa a interface moderna e internamente
traduz os dados para o formato exigido pelo legado.
Esse padrão garante inversão de dependência e compatibilidade entre sistemas.
*/

import java.util.HashMap;

public class AdaptadorSistemaBancario implements ProcessadorTransacoes{

    private SistemaBancarioLegado legado;

    public AdaptadorSistemaBancario(SistemaBancarioLegado legado) {
        this.legado = legado;
    }

    @Override
    public void autorizar(String cartao, double valor, String moeda) {
        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put("cartao", cartao);
        parametros.put("valor", valor);
        parametros.put("codigoMoeda", converterMoeda(moeda));
        parametros.put("idTransacao", System.currentTimeMillis()); 

        legado.processarTransacao(parametros);
    }

    private int converterMoeda(String moeda) {
        return switch (moeda) {
            case "USD" -> 1;
            case "EUR" -> 2;
            case "BRL" -> 3;
            default -> 0;
        };
    }
}

