package repository;

import java.io.*;

public class LoginRepository {
    private static final String ARQUIVO = "dados/senha.txt";

    public String[] carregarLogin() {
        ArquivoUtil.criarPastaDados();
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            salvarLogin("admin", "1234");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;

            while ((linha = reader.readLine()) != null) {
                if (linha.trim().isEmpty() || linha.toUpperCase().startsWith("USUARIO")) {
                    continue;
                }

                String[] dados = linha.split("\\|");

                if (dados.length >= 2) {
                    return new String[] {dados[0].trim(), dados[1].trim()};
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar login: " + e.getMessage());
        }

        return new String[] {"admin", "1234"};
    }

    public void salvarLogin(String usuario, String senha) {
        ArquivoUtil.criarPastaDados();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            writer.write("USUARIO | SENHA");
            writer.newLine();
            writer.write(usuario + " | " + senha);
        } catch (IOException e) {
            System.out.println("Erro ao salvar login: " + e.getMessage());
        }
    }
}
