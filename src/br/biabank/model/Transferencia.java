package br.biabank.model;

import br.biabank.exception.BancoException;

import java.io.Serializable;

/**
 * Representa uma transferência entre duas contas.
 * Conceito POO: Herança (estende Transacao), Composição (referencia origem e destino)
 */
public class Transferencia extends Transacao implements Serializable {

    private static final long serialVersionUID = 1L;

    private Conta origem;
    private Conta destino;

    public Transferencia(Conta origem, Conta destino, double valor) {
        super(valor);
        this.origem = origem;
        this.destino = destino;
        this.descricao = String.format("Transferência de %s para %s",
                origem.getNumeroConta(), destino.getNumeroConta());
    }

    /**
     * Executa o saque na origem e depósito no destino atomicamente.
     * Se o saque falhar (ex: SaldoInsuficiente), o depósito não ocorre.
     */
    @Override
    public void executar() throws BancoException {
        origem.sacar(valor);      // pode lançar SaldoInsuficienteException
        destino.depositar(valor); // só executa se o saque teve sucesso

        origem.adicionarTransacao(this);
        destino.adicionarTransacao(this);
        this.executada = true;
    }

    @Override
    public String getTipo() {
        return "TRANSFERÊNCIA";
    }

    public Conta getOrigem() { return origem; }
    public Conta getDestino() { return destino; }
}
