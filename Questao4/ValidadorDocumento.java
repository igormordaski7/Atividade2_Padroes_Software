public abstract class ValidadorDocumento {

    protected ValidadorDocumento proximo;
    protected static int falhas = 0;

    public ValidadorDocumento definirProximo(ValidadorDocumento proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public void validar(String documento) {
        if (falhas >= 3) {
            System.out.println("Cadeia interrompida! Limite de falhas atingido.");
            return;
        }

        if (executarValidacao(documento)) {
            if (proximo != null) proximo.validar(documento);
        } else {
            falhas++;
            System.out.println("Falha #" + falhas + " no validador: " + this.getClass().getSimpleName());
            if (falhas < 3 && proximo != null) proximo.validar(documento);
        }
    }

    protected abstract boolean executarValidacao(String documento);
}
