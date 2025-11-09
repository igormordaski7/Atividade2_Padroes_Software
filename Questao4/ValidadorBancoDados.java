/* Cada classe abaixo representa um validador especializado.
A ordem de execução e as dependências foram definidas conforme o enunciado. */

public class ValidadorBancoDados extends ValidadorDocumento{

    @Override
    protected boolean executarValidacao(String documento) {
        System.out.println("Verificando duplicidade no banco de dados...");
        return true;
    }
}
