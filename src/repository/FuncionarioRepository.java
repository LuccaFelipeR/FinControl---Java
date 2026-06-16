package repository;

import model.ContaBancaria;
import model.Funcionario;

import java.io.*;
import java.util.ArrayList;

public class FuncionarioRepository {
    private static final String ARQUIVO = "dados/funcionarios.txt";

    public void salvar(ArrayList<Funcionario> funcionarios) {
        ArquivoUtil.criarPastaDados();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            writer.write("NOME | CPF | SALARIO | BANCO | AGENCIA | CONTA | SALDO");
            writer.newLine();

            for (Funcionario funcionario : funcionarios) {
                writer.write(funcionario.paraArquivo());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar funcionarios: " + e.getMessage());
        }
    }

    public ArrayList<Funcionario> carregar() {
        ArquivoUtil.criarPastaDados();
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            salvar(funcionarios);
            return funcionarios;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;

            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty() || linha.toUpperCase().startsWith("NOME")) {
                    continue;
                }

                String[] dados = linha.split("\\|");

                if (dados.length >= 7) {
                    String nome = dados[0].trim();
                    String cpf = dados[1].trim();
                    double salario = Double.parseDouble(dados[2].trim().replace(",", "."));
                    String banco = dados[3].trim();
                    String agencia = dados[4].trim();
                    String conta = dados[5].trim();
                    double saldo = Double.parseDouble(dados[6].trim().replace(",", "."));

                    ContaBancaria contaBancaria = new ContaBancaria(banco, agencia, conta, saldo);
                    Funcionario funcionario = new Funcionario(nome, cpf, salario, contaBancaria);
                    funcionarios.add(funcionario);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar funcionarios: " + e.getMessage());
        }

        return funcionarios;
    }
}
