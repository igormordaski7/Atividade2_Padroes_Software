/* Cada classe abaixo representa um estado distinto da usina,
com sua própria lógica e possível transição para o próximo estado. */

public class OperacaoNormal implements EstadoUsina{

    public void verificarTransicao(UsinaNuclear contexto) {
        if (contexto.getTemperatura() > 300) {
            contexto.setEstado(new AlertaAmarelo());
            System.out.println("Transição: OPERACAO_NORMAL -> ALERTA_AMARELO.");
        }
    }

    public String getNome() { 
        return "OPERACAO_NORMAL"; 
    }
}
