package br.biabank.exception;

/**
 * Exceção base de todo o sistema bancário.
 * Conceito POO: Herança (superclasse de todas as exceções do banco)
 *              Todas as exceções do sistema estendem esta classe.
 */
public class BancoException extends Exception {

    private static final long serialVersionUID = 1L;

    public BancoException(String mensagem) {
        super(mensagem);
    }

    public BancoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
