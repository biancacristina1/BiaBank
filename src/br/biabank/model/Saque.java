package br.biabank.model;

import br.biabank.exception.BancoException;

import java.io.Serializable;

/**
 * Representa uma operação de saque em uma conta.
 * Conceito POO: Herança (estende Transacao), Polimorfismo (sacar() de CC vs Poupança)
 */
public class Saque extends Transacao implements Serializable {

    private static final long serialVersionUID = 1L;

    private Conta origem;

    public Saque(Conta origem, double valor) {
        super(valor);
        this.origem = origem;
        this.descricao = "Saque da conta " + origem.getNumeroConta();
    }

    /**
     * Chama origem.sacar() — polimorfismo decide se é CC (com limite) ou Poupança (sem limite).
     */
    @Override
    public void executar() throws BancoException {
        origem.sacar(valor); // POLIMORFISMO: comportamento depende do tipo de conta
        origem.adicionarTransacao(this);
        this.executada = true;
    }

    @Override
    public String getTipo() {
        return "SAQUE";
    }

    public Conta getOrigem() { return origem; }
}
