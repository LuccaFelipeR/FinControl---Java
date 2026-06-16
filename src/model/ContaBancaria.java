package model;

import java.util.Locale;

public class ContaBancaria {
    private String banco;
    private String agencia;
    private String conta;
    private double saldo;

    public ContaBancaria(String banco, String agencia, String conta) {
        this.banco = banco;
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = 0.0;
    }

    public ContaBancaria(String banco, String agencia, String conta, double saldo) {
        this.banco = banco;
        this.agencia = agencia;
        this.conta = conta;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getConta() {
        return conta;
    }

    public void setConta(String conta) {
        this.conta = conta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String paraArquivo() {
        return banco + " | " + agencia + " | " + conta + " | " + String.format(Locale.US, "%.2f", saldo);
    }

    @Override
    public String toString() {
        return "Banco: " + banco +
                " | Agencia: " + agencia +
                " | Conta: " + conta +
                " | Saldo: R$ " + String.format(Locale.US, "%.2f", saldo);
    }
}
