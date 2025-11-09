public class Manutencao implements EstadoUsina{

    public void verificarTransicao(UsinaNuclear contexto) {
        System.out.println("A usina está em modo MANUTENÇÃO. Nenhuma transição será executada.");
    }
    
    public String getNome() { 
        return "MANUTENCAO"; 
    }
}
