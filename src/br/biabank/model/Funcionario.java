package br.biabank.model;

import java.io.Serializable;

/**
 * Representa um funcionário do banco (gerente, atendente, etc).
 * Conceito POO: Herança (estende Pessoa)
 */
public class Funcionario extends Pessoa implements Serializable {

    private static final long serialVersionUID = 1L;

    private String matricula;
    private double salario;
    private String cargo;

    public Funcionario(String nome, String cpf, String email, String telefone,
                       String matricula, String cargo, double salario) {
        super(nome, cpf, email, telefone);
        this.matricula = matricula;
        this.cargo = cargo;
        this.salario = salario;
    }

    @Override
    public String getTipo() {
        return "Funcionário - " + cargo;
    }

    public void aplicarAumento(double percentual) {
        if (percentual <= 0) return;
        this.salario += this.salario * (percentual / 100);
    }

    public String getMatricula() { return matricula; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    @Override
    public String toString() {
        return String.format("Funcionário: %s | Matrícula: %s | Cargo: %s | Salário: R$ %.2f",
                nome, matricula, cargo, salario);
    }
}
