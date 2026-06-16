package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class PagamentoSalario {
    private String nomeFuncionario;
    private String cpfFuncionario;
    private double valor;
    private LocalDateTime data;
    private String status;

    public static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public PagamentoSalario(Funcionario funcionario) {
        Pagavel pagavel = funcionario;
        this.nomeFuncionario = funcionario.getNome();
        this.cpfFuncionario = funcionario.getCpf();
        this.valor = pagavel.calcularPagamento();
        this.data = LocalDateTime.now();
        this.status = "PENDENTE";
    }

    public PagamentoSalario(String nomeFuncionario, String cpfFuncionario, double valor, LocalDateTime data, String status) {
        this.nomeFuncionario = nomeFuncionario;
        this.cpfFuncionario = cpfFuncionario;
        this.valor = valor;
        this.data = data;
        this.status = status;
    }

    public void realizarPagamento(Funcionario funcionario) {
        if (funcionario == null || funcionario.getContaBancaria() == null) {
            status = "ERRO";
            return;
        }

        funcionario.getContaBancaria().depositar(valor);
        data = LocalDateTime.now();
        status = "PAGO";
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public String getCpfFuncionario() {
        return cpfFuncionario;
    }

    public double getValor() {
        return valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public String getStatus() {
        return status;
    }

    public String paraArquivo() {
        return nomeFuncionario + " | " +
                cpfFuncionario + " | " +
                String.format(Locale.US, "%.2f", valor) + " | " +
                data.format(FORMATO_DATA) + " | " +
                status;
    }

    @Override
    public String toString() {
        return nomeFuncionario +
                " | CPF: " + cpfFuncionario +
                " | Valor: R$ " + String.format(Locale.US, "%.2f", valor) +
                " | Data: " + data.format(FORMATO_DATA) +
                " | Status: " + status;
    }
}
