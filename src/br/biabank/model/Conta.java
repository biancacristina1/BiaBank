package br.biabank.model;

import br.biabank.exception.SaldoInsuficienteException;
import br.biabank.exception.ValorInvalidoException;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstrata que representa uma conta bancária genérica.
 * Conceito POO: Abstração, Polimorfismo (sacar() é implementado diferente em cada subtipo)
 *              Composição: possui um titular (Cliente) e lista de transações
 */
public abstract class Conta implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String numeroConta;
    protected double saldo;
    protected Cliente titular;
    protected boolean ativa;
    protected List<Transacao> historico;

    public Conta(String numeroConta, Cliente titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
        this.ativa = true;
        this.historico = new ArrayList<>();
    }

    /**
     * Método abstrato: ContaCorrente permite limite, ContaPoupanca só saldo disponível.
     * Conceito POO: Polimorfismo
     */
    public abstract void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException;

    /**
     * Método concreto compartilhado por todas as contas.
     */
    public void depositar(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException(valor, "O valor do depósito deve ser positivo.");
        }
        this.saldo += valor;
    }

    /**
     * Retorna o tipo da conta (usado para exibição e relatórios).
     */
    public abstract String getTipoConta();

    /**
     * Método auxiliar para validar saldo antes do saque.
     * Lança exceção customizada se saldo for insuficiente.
     */
    protected void validarSaldoParaSaque(double valor, double disponivel) throws SaldoInsuficienteException {
        if (valor > disponivel) {
            throw new SaldoInsuficienteException(disponivel, valor);
        }
    }

    protected void validarValorPositivo(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException(valor, "O valor deve ser maior que zero.");
        }
    }

    public void adicionarTransacao(Transacao transacao) {
        this.historico.add(transacao);
    }

    public void encerrar() { this.ativa = false; }

    // Getters e Setters
    public String getNumeroConta() { return numeroConta; }
    public double getSaldo() { return saldo; }
    public Cliente getTitular() { return titular; }
    public boolean isAtiva() { return ativa; }
    public List<Transacao> getHistorico() { return historico; }

    @Override
    public String toString() {
        return String.format("[%s] Conta: %s | Titular: %s | Saldo: R$ %.2f | %s",
                getTipoConta(), numeroConta, titular.getNome(), saldo,
                ativa ? "ATIVA" : "ENCERRADA");
    }
}
