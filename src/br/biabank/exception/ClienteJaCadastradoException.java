package br.biabank.exception;

/**
 * Lançada quando se tenta cadastrar um cliente com CPF já existente no sistema.
 */
public class ClienteJaCadastradoException extends BancoException {

    private static final long serialVersionUID = 1L;

    private String cpf;

    public ClienteJaCadastradoException(String cpf) {
        super("Já existe um cliente cadastrado com o CPF: " + cpf);
        this.cpf = cpf;
    }

    public String getCpf() { return cpf; }
}
