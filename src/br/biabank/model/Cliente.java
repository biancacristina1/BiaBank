package br.biabank.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa um cliente do banco.
 * Conceito POO: Herança (estende Pessoa) e Composição (possui lista de Contas)
 */
public class Cliente extends Pessoa implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<Conta> contas;
    private LocalDate dataCadastro;
    private String endereco;

    public Cliente(String nome, String cpf, String email, String telefone, String endereco) {
        super(nome, cpf, email, telefone);
        this.contas = new ArrayList<>();
        this.dataCadastro = LocalDate.now();
        this.endereco = endereco;
    }

    @Override
    public String getTipo() {
        return "Cliente";
    }

    public void adicionarConta(Conta conta) {
        this.contas.add(conta);
    }

    public void removerConta(Conta conta) {
        this.contas.remove(conta);
    }

    public List<Conta> getContas() { return contas; }
    public LocalDate getDataCadastro() { return dataCadastro; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    @Override
    public String toString() {
        return String.format("Cliente: %s | CPF: %s | Contas: %d | Cadastro: %s",
                nome, cpf, contas.size(),
                dataCadastro.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }
}
