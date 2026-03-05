package br.biabank.model;

import br.biabank.exception.SaldoInsuficienteException;
import br.biabank.exception.ValorInvalidoException;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Conta Poupança: rende juros mensais, saque restrito ao saldo disponível.
 * Conceito POO: Herança (estende Conta) e Polimorfismo (sacar() sem limite)
 */
public class ContaPoupanca extends Conta implements Serializable {

    private static final long serialVersionUID = 1L;

    private double taxaRendimentoMensal;
    private LocalDate dataAniversario; // dia do mês em que rende juros
    private int diaAniversario;

    public ContaPoupanca(String numeroConta, Cliente titular) {
        super(numeroConta, titular);
        this.taxaRendimentoMensal = 0.005; // 0.5% ao mês
        this.dataAniversario = LocalDate.now();
        this.diaAniversario = LocalDate.now().getDayOfMonth();
    }

    /**
     * Saque na Conta Poupança é restrito apenas ao saldo disponível (sem limite).
     * Polimorfismo: comportamento diferente de ContaCorrente.sacar()
     */
    @Override
    public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        validarValorPositivo(valor);
        validarSaldoParaSaque(valor, saldo); // apenas o saldo, sem limite
        this.saldo -= valor;
    }

    /**
     * Aplica o rendimento mensal sobre o saldo atual.
     * Chamado pelo BancoService na data de aniversário da conta.
     */
    public void renderJuros() {
        double rendimento = this.saldo * taxaRendimentoMensal;
        this.saldo += rendimento;
        System.out.printf("Rendimento aplicado: R$ %.2f (%.2f%%)%n",
                rendimento, taxaRendimentoMensal * 100);
    }

    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }

    public double getTaxaRendimentoMensal() { return taxaRendimentoMensal; }
    public void setTaxaRendimentoMensal(double taxa) { this.taxaRendimentoMensal = taxa; }
    public int getDiaAniversario() { return diaAniversario; }

    @Override
    public String toString() {
        return String.format("[Conta Poupança] %s | Titular: %s | Saldo: R$ %.2f | Taxa: %.2f%%",
                numeroConta, titular.getNome(), saldo, taxaRendimentoMensal * 100);
    }
}
