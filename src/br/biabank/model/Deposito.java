package br.biabank.model;

import br.biabank.exception.BancoException;

import java.io.Serializable;

/**
 * Representa uma operação de depósito em uma conta.
 * Conceito POO: Herança (estende Transacao) e Composição (tem referência à conta destino)
 */
public class Deposito extends Transacao implements Serializable {

    private static final long serialVersionUID = 1L;

    private Conta destino;

    public Deposito(Conta destino, double valor) {
        super(valor);
        this.destino = destino;
        this.descricao = "Depósito em conta " + destino.getNumeroConta();
    }

    @Override
    public void executar() throws BancoException {
        destino.depositar(valor);
        destino.adicionarTransacao(this);
        this.executada = true;
    }

    @Override
    public String getTipo() {
        return "DEPÓSITO";
    }

    public Conta getDestino() { return destino; }
}
