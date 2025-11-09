/* Cada classe abaixo representa um estado distinto da usina,
com sua própria lógica e possível transição para o próximo estado. */

public class AlertaVermelho implements EstadoUsina{

    public void verificarTransicao(UsinaNuclear contexto) {
        if (contexto.isResfriamentoFalhou()) {
            contexto.setEstado(new Emergencia());
            System.out.println("Transição: ALERTA_VERMELHO -> EMERGENCIA.");
        }
    }
    public String getNome() { 
        return "ALERTA_VERMELHO"; 
    }
}
