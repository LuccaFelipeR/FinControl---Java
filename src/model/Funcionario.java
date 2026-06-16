package model;

import java.util.Locale;

public class Funcionario extends Pessoa implements Pagavel {
    private double salario;
    private ContaBancaria contaBancaria;

    public Funcionario(String nome, String cpf, double salario, ContaBancaria contaBancaria) {
        super(nome, cpf);
        this.salario = salario;
        this.contaBancaria = contaBancaria;
    }

    @Override
    public String getTipo() {
        return "Funcionario";
    }

    @Override
    public double calcularPagamento() {
        return salario;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public ContaBancaria getContaBancaria() {
        return contaBancaria;
    }

    public void setContaBancaria(ContaBancaria contaBancaria) {
        this.contaBancaria = contaBancaria;
    }

    public String paraArquivo() {
        return getNome() + " | " +
                getCpf() + " | " +
                String.format(Locale.US, "%.2f", salario) + " | " +
                contaBancaria.getBanco() + " | " +
                contaBancaria.getAgencia() + " | " +
                contaBancaria.getConta() + " | " +
                String.format(Locale.US, "%.2f", contaBancaria.getSaldo());
    }

    @Override
    public String toString() {
        return getNome() +
                " | CPF: " + getCpf() +
                " | Salario: R$ " + String.format(Locale.US, "%.2f", salario) +
                "\n" + contaBancaria;
    }
}
