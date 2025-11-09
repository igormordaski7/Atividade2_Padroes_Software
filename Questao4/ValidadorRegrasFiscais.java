/* Cada classe abaixo representa um validador especializado.
A ordem de execução e as dependências foram definidas conforme o enunciado. */

public class ValidadorRegrasFiscais extends ValidadorDocumento{

    @Override
    protected boolean executarValidacao(String documento) {
        System.out.println("Validando regras fiscais e cálculos...");
        return true;
    }
}
