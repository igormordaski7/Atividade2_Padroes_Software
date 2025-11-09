/* Cada classe abaixo representa um estado distinto da usina,
com sua própria lógica e possível transição para o próximo estado. */

public class Desligada implements EstadoUsina{

   public void verificarTransicao(UsinaNuclear contexto) {
        if (contexto.getTemperatura() > 300) {
            contexto.setEstado(new OperacaoNormal());
            System.out.println("Mudança para OPERACAO_NORMAL.");
        }
    }

    public String getNome() { 
        return "DESLIGADA"; 
    }
}
