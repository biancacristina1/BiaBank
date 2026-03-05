package br.biabank.exception;

/**
 * Lançada quando uma conta buscada pelo número não existe no sistema.
 */
public class ContaNaoEncontradaException extends BancoException {

    private static final long serialVersionUID = 1L;

    private String numeroConta;

    public ContaNaoEncontradaException(String numeroConta) {
        super("Conta não encontrada: " + numeroConta);
        this.numeroConta = numeroConta;
    }

    public String getNumeroConta() { return numeroConta; }
}
