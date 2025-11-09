/* DECISÃO DE DESIGN:
O padrão Chain of Responsibility foi usado porque o sistema precisa aplicar
várias validações em sequência sem acoplamento entre elas.
Cada validador é independente e decide se passa a requisição adiante.
O mecanismo de "circuit breaker" e controle de falhas foi adicionado à cadeia. */

public class Main {

    public static void main(String[] args) {
        
        ValidadorDocumento v1 = new ValidadorSchemaXML();
        ValidadorDocumento v2 = new ValidadorCertificadoDigital();
        ValidadorDocumento v3 = new ValidadorRegrasFiscais();
        ValidadorDocumento v4 = new ValidadorBancoDados();
        ValidadorDocumento v5 = new ValidadorSefaz();

        v1.definirProximo(v2);
        v2.definirProximo(v3);
        v3.definirProximo(v4);
        v4.definirProximo(v5);

        v1.validar("<xml>NotaFiscal</xml>");
    }
}


/* Justificativa:
O padrão Chain of Responsibility foi escolhido porque permite criar uma cadeia de
validadores independentes, promovendo baixo acoplamento e fácil manutenção.
A interrupção após 3 falhas implementa o "circuit breaker" e garante robustez.
Essa estrutura segue o princípio de responsabilidade única e aberto/fechado do SOLID. */