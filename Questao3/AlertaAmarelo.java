/* Cada classe abaixo representa um estado distinto da usina,
com sua própria lógica e possível transição para o próximo estado. */

public class AlertaAmarelo implements EstadoUsina{

    private long tempoInicio = System.currentTimeMillis();

    public void verificarTransicao(UsinaNuclear contexto) {
        long tempo = (System.currentTimeMillis() - tempoInicio) / 1000;
        if (contexto.getTemperatura() > 400 && tempo > 30) {
            contexto.setEstado(new AlertaVermelho());
            System.out.println("Transição: ALERTA_AMARELO -> ALERTA_VERMELHO.");
        }
    }

    public String getNome() { 
        return "ALERTA_AMARELO"; 
    }
}
