/* Cada classe abaixo representa um estado distinto da usina,
com sua própria lógica e possível transição para o próximo estado. */

public class Emergencia implements EstadoUsina{

    public void verificarTransicao(UsinaNuclear contexto) {
        System.out.println("Estado EMERGENCIA ativo. Ações críticas devem ser executadas.");
    }

    public String getNome() { 
        return "EMERGENCIA"; 
    }  
}
