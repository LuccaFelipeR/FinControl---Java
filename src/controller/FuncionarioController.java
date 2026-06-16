package controller;

import model.ContaBancaria;
import model.Funcionario;
import repository.FuncionarioRepository;

import java.util.ArrayList;

public class FuncionarioController {
    private ArrayList<Funcionario> funcionarios;
    private FuncionarioRepository repository;

    public FuncionarioController() {
        repository = new FuncionarioRepository();
        funcionarios = repository.carregar();
    }

    public boolean cadastrarFuncionario(String nome, String cpf, double salario, String banco, String agencia, String conta) {
        if (buscarFuncionarioPorCpf(cpf) != null) {
            return false;
        }

        ContaBancaria contaBancaria = new ContaBancaria(banco, agencia, conta);
        Funcionario funcionario = new Funcionario(nome, cpf, salario, contaBancaria);
        funcionarios.add(funcionario);
        repository.salvar(funcionarios);
        return true;
    }

    public ArrayList<Funcionario> listarFuncionarios() {
        return funcionarios;
    }

    public Funcionario buscarFuncionarioPorCpf(String cpf) {
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                return funcionario;
            }
        }

        return null;
    }

    public boolean atualizarFuncionario(String cpf, String novoNome, double novoSalario, String banco, String agencia, String conta) {
        Funcionario funcionario = buscarFuncionarioPorCpf(cpf);

        if (funcionario == null) {
            return false;
        }

        double saldoAtual = funcionario.getContaBancaria().getSaldo();
        ContaBancaria novaConta = new ContaBancaria(banco, agencia, conta, saldoAtual);

        funcionario.setNome(novoNome);
        funcionario.setSalario(novoSalario);
        funcionario.setContaBancaria(novaConta);

        repository.salvar(funcionarios);
        return true;
    }

    public boolean removerFuncionario(String cpf) {
        Funcionario funcionario = buscarFuncionarioPorCpf(cpf);

        if (funcionario == null) {
            return false;
        }

        funcionarios.remove(funcionario);
        repository.salvar(funcionarios);
        return true;
    }

    public void salvar() {
        repository.salvar(funcionarios);
    }
}
