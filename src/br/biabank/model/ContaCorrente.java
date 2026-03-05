package br.biabank.model;

import br.biabank.exception.SaldoInsuficienteException;
import br.biabank.exception.ValorInvalidoException;

import java.io.Serializable;

/**
 * Conta Corrente: permite uso de limite além do saldo disponível.
 * Conceito POO: Herança (estende Conta) e Polimorfismo (sacar() com lógica de limite)
 */
public class ContaCorrente extends Conta implements Serializable {

    private static final long serialVersionUID = 1L;

    private double limite;
    private double taxaManutencaoMensal;

    public ContaCorrente(String numeroConta, Cliente titular, double limite) {
        super(numeroConta, titular);
        this.limite = limite;
        this.taxaManutencaoMensal = 12.50;
    }

    public ContaCorrente(String numeroConta, Cliente titular) {
        this(numeroConta, titular, 500.0); // limite padrão
    }

    /**
     * Saque na Conta Corrente usa saldo + limite.
     * Polimorfismo: comportamento diferente do ContaPoupanca.sacar()
     */
    @Override
    public void sacar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        validarValorPositivo(valor);
        double disponivel = saldo + limite;
        validarSaldoParaSaque(valor, disponivel);
        this.saldo -= valor;
    }

    /**
     * Cobra a taxa mensal de manutenção da conta.
     */
    public void cobrarTaxaManutencao() {
        this.saldo -= taxaManutencaoMensal;
    }

    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }

    public double getLimite() { return limite; }
    public void setLimite(double limite) { this.limite = limite; }
    public double getTaxaManutencaoMensal() { return taxaManutencaoMensal; }
    public void setTaxaManutencaoMensal(double taxa) { this.taxaManutencaoMensal = taxa; }

    public double getSaldoDisponivel() {
        return saldo + limite;
    }

    @Override
    public String toString() {
        return String.format("[Conta Corrente] %s | Titular: %s | Saldo: R$ %.2f | Limite: R$ %.2f | Disponível: R$ %.2f",
                numeroConta, titular.getNome(), saldo, limite, getSaldoDisponivel());
    }
}
