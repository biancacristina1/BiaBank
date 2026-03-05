package br.biabank.exception;

/**
 * Lançada quando um valor fornecido para uma operação é inválido (negativo ou zero).
 */
public class ValorInvalidoException extends BancoException {

    private static final long serialVersionUID = 1L;

    private double valor;

    public ValorInvalidoException(double valor, String mensagem) {
        super(String.format("Valor inválido: R$ %.2f. %s", valor, mensagem));
        this.valor = valor;
    }

    public double getValor() { return valor; }
}
