package br.biabank.exception;

/**
 * Lançada quando o saldo disponível é insuficiente para a operação solicitada.
 * Conceito POO: Herança (estende BancoException), Encapsulamento (guarda detalhes do erro)
 */
public class SaldoInsuficienteException extends BancoException {

    private static final long serialVersionUID = 1L;

    private double saldoDisponivel;
    private double valorSolicitado;

    public SaldoInsuficienteException(double saldoDisponivel, double valorSolicitado) {
        super(String.format(
                "Saldo insuficiente! Disponível: R$ %.2f | Solicitado: R$ %.2f | Diferença: R$ %.2f",
                saldoDisponivel,
                valorSolicitado,
                valorSolicitado - saldoDisponivel
        ));
        this.saldoDisponivel = saldoDisponivel;
        this.valorSolicitado = valorSolicitado;
    }

    public double getSaldoDisponivel() { return saldoDisponivel; }
    public double getValorSolicitado() { return valorSolicitado; }
    public double getDiferenca() { return valorSolicitado - saldoDisponivel; }
}
