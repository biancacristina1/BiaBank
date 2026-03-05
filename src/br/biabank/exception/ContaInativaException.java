package br.biabank.exception;

/**
 * Lançada quando se tenta operar em uma conta que foi encerrada/inativa.
 */
public class ContaInativaException extends BancoException {

    private static final long serialVersionUID = 1L;

    private String numeroConta;

    public ContaInativaException(String numeroConta) {
        super("Operação recusada. A conta " + numeroConta + " está inativa/encerrada.");
        this.numeroConta = numeroConta;
    }

    public String getNumeroConta() { return numeroConta; }
}
