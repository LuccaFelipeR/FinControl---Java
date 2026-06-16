package repository;

import model.PagamentoSalario;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class PagamentoRepository {
    private static final String ARQUIVO = "dados/pagamentos.txt";

    public void salvar(ArrayList<PagamentoSalario> pagamentos) {
        ArquivoUtil.criarPastaDados();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            writer.write("FUNCIONARIO | CPF | VALOR | DATA | STATUS");
            writer.newLine();

            for (PagamentoSalario pagamento : pagamentos) {
                writer.write(pagamento.paraArquivo());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar pagamentos: " + e.getMessage());
        }
    }

    public ArrayList<PagamentoSalario> carregar() {
        ArquivoUtil.criarPastaDados();
        ArrayList<PagamentoSalario> pagamentos = new ArrayList<>();
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            salvar(pagamentos);
            return pagamentos;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;

            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty() || linha.toUpperCase().startsWith("FUNCIONARIO")) {
                    continue;
                }

                String[] dados = linha.split("\\|");

                if (dados.length >= 5) {
                    String nome = dados[0].trim();
                    String cpf = dados[1].trim();
                    double valor = Double.parseDouble(dados[2].trim().replace(",", "."));
                    LocalDateTime data = LocalDateTime.parse(dados[3].trim(), PagamentoSalario.FORMATO_DATA);
                    String status = dados[4].trim();

                    PagamentoSalario pagamento = new PagamentoSalario(nome, cpf, valor, data, status);
                    pagamentos.add(pagamento);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar pagamentos: " + e.getMessage());
        }

        return pagamentos;
    }
}
