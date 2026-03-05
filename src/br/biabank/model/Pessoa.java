package br.biabank.model;

import java.io.Serializable;

/**
 * Classe abstrata base para todas as pessoas do sistema bancário.
 * Conceito POO: Abstração e Herança (superclasse de Cliente e Funcionario)
 */
public abstract class Pessoa implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String nome;
    protected String cpf;
    protected String email;
    protected String telefone;

    public Pessoa(String nome, String cpf, String email, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
    }

    // Método abstrato: cada subclasse define seu próprio tipo
    public abstract String getTipo();

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String toString() {
        return String.format("[%s] %s | CPF: %s | Email: %s",
                getTipo(), nome, cpf, email);
    }
}
