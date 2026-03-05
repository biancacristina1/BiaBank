package br.biabank.model;

import br.biabank.exception.BancoException;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe abstrata que representa uma transação bancária.
 * Conceito POO: Abstração e Polimorfismo (executar() implementado diferente em cada subtipo)
 */
public abstract class Transacao implements Serializable {

    private static final long serialVersionUID = 1L;

    protected double valor;
    protected LocalDateTime dataHora;
    protected String descricao;
    protected boolean executada;

    public Transacao(double valor) {
        this.valor = valor;
        this.dataHora = LocalDateTime.now();
        this.executada = false;
    }

    /**
     * Executa a transação. Cada subclasse implementa de forma diferente.
     * Conceito POO: Polimorfismo
     */
    public abstract void executar() throws BancoException;

    /**
     * Retorna o tipo da transação para exibição no extrato.
     */
    public abstract String getTipo();

    public double getValor() { return valor; }
    public LocalDateTime getDataHora() { return dataHora; }
    public String getDescricao() { return descricao; }
    public boolean isExecutada() { return executada; }

    @Override
    public String toString() {
        return String.format("[%s] %s | R$ %.2f | %s",
                getTipo(),
                descricao,
                valor,
                dataHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
    }
}
