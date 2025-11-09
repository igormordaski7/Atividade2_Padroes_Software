/* DECISÃO DE DESIGN:
A classe UsinaNuclear atua como o "Contexto" do padrão State.
Ela mantém o estado atual e delega o comportamento para ele. */

public class UsinaNuclear {

    private EstadoUsina estadoAtual;
    private boolean modoManutencao = false;
    private double temperatura;
    private boolean resfriamentoFalhou;

    public UsinaNuclear() {
        this.estadoAtual = new Desligada();
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public void setResfriamentoFalhou(boolean falhou) {
        this.resfriamentoFalhou = falhou;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public boolean isResfriamentoFalhou() {
        return resfriamentoFalhou;
    }

    public void setEstado(EstadoUsina novoEstado) {
        this.estadoAtual = novoEstado;
    }

    public String getEstado() {
        return estadoAtual.getNome();
    }
    public void verificar() {
        if (modoManutencao) {
            System.out.println("[MANUTENÇÃO] Nenhuma verificação de transição será executada.");
            return;
        }
        estadoAtual.verificarTransicao(this);
    }

    public void ativarModoManutencao() {
        modoManutencao = true;
        this.estadoAtual = new Manutencao();
        System.out.println("Modo manutenção ativado!");
    }

    public void desativarModoManutencao() {
        modoManutencao = false;
        this.estadoAtual = new Desligada();
        System.out.println("Modo manutenção desativado. Voltando ao estado DESLIGADA.");
    }
}
