/* Cada classe abaixo representa um validador especializado.
A ordem de execução e as dependências foram definidas conforme o enunciado. */

public class ValidadorSefaz extends ValidadorDocumento{

    @Override
    protected boolean executarValidacao(String documento) {
        System.out.println("Consultando SEFAZ online...");
        return true;
    }
}
