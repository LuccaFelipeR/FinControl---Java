package view;

import controller.FuncionarioController;
import controller.LoginController;
import controller.PagamentoController;
import model.Funcionario;
import model.PagamentoSalario;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class MenuView {
    private Scanner scanner;
    private LoginController loginController;
    private FuncionarioController funcionarioController;
    private PagamentoController pagamentoController;

    public MenuView(LoginController loginController, FuncionarioController funcionarioController,
            PagamentoController pagamentoController) {
        this.scanner = new Scanner(System.in);
        this.loginController = loginController;
        this.funcionarioController = funcionarioController;
        this.pagamentoController = pagamentoController;
    }

    public void iniciar() {
        exibirCabecalho();

        if (!realizarLogin()) {
            System.out.println("Login nao realizado. Sistema encerrado.");
            return;
        }

        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarFuncionario();
                    break;

                case 2:
                    listarFuncionarios();
                    break;

                case 3:
                    consultarFuncionario();
                    break;

                case 4:
                    atualizarFuncionario();
                    break;

                case 5:
                    removerFuncionario();
                    break;

                case 6:
                    realizarPagamento();
                    break;

                case 7:
                    gerarRelatorio();
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private void exibirCabecalho() {
        System.out.println("==================================");
        System.out.println("            FINCONTROL");
        System.out.println(" Sistema de Pagamento de Salarios");
        System.out.println("==================================");
    }

    private boolean realizarLogin() {
        while (true) {
            for (int tentativa = 1; tentativa <= 3; tentativa++) {
                String usuario = lerTexto("Usuario: ");
                String senha = lerTexto("Senha: ");

                if (loginController.autenticar(usuario, senha)) {
                    System.out.println("Login realizado com sucesso!");
                    return true;
                }

                System.out.println("Usuario ou senha incorretos. Tentativa " + tentativa + " de 3.");
            }

            System.out.println("Voce errou a senha 3 vezes.");
            String resposta = lerTexto("Deseja trocar a senha? S/N: ");

            if (resposta.equalsIgnoreCase("S")) {
                if (trocarSenha()) {
                    System.out.println("Faca login novamente com a nova senha.");
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
    }

    private boolean trocarSenha() {
        String usuario = lerTexto("Confirme o usuario: ");

        if (!usuario.equals(loginController.getUsuario())) {
            System.out.println("Usuario nao encontrado. A senha nao foi alterada.");
            return false;
        }

        String novaSenha;
        String confirmarSenha;

        do {
            novaSenha = lerTexto("Nova senha: ");
            confirmarSenha = lerTexto("Confirme a nova senha: ");

            if (novaSenha.length() < 4) {
                System.out.println("A senha deve ter pelo menos 4 caracteres.");
            } else if (!novaSenha.equals(confirmarSenha)) {
                System.out.println("As senhas nao conferem.");
            }
        } while (novaSenha.length() < 4 || !novaSenha.equals(confirmarSenha));

        loginController.alterarSenha(novaSenha);
        System.out.println("Senha alterada com sucesso!");
        return true;
    }

    private void exibirMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1 - Cadastrar funcionario");
        System.out.println("2 - Listar funcionarios");
        System.out.println("3 - Consultar funcionario por CPF");
        System.out.println("4 - Atualizar funcionario");
        System.out.println("5 - Remover funcionario");
        System.out.println("6 - Realizar pagamento de salario");
        System.out.println("7 - Gerar relatorio de pagamentos");
        System.out.println("0 - Sair");
    }

    private void cadastrarFuncionario() {
        System.out.println("\n===== CADASTRAR FUNCIONARIO =====");

        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        double salario = lerDouble("Salario: ");

        System.out.println("\n===== CONTA BANCARIA =====");
        String banco = lerTexto("Banco: ");
        String agencia = lerTexto("Agencia: ");
        String conta = lerTexto("Conta: ");

        boolean cadastrado = funcionarioController.cadastrarFuncionario(nome, cpf, salario, banco, agencia, conta);

        if (cadastrado) {
            System.out.println("Funcionario cadastrado com sucesso!");
        } else {
            System.out.println("Ja existe funcionario com esse CPF.");
        }
    }

    private void listarFuncionarios() {
        ArrayList<Funcionario> funcionarios = funcionarioController.listarFuncionarios();

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionario cadastrado.");
            return;
        }

        System.out.println("\n========== FUNCIONARIOS ==========");

        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario);
            System.out.println("----------------------------------");
        }
    }

    private void consultarFuncionario() {
        String cpf = lerTexto("Digite o CPF: ");
        Funcionario funcionario = funcionarioController.buscarFuncionarioPorCpf(cpf);

        if (funcionario == null) {
            System.out.println("Funcionario nao encontrado.");
        } else {
            System.out.println("\nFuncionario encontrado:");
            System.out.println(funcionario);
        }
    }

    private void atualizarFuncionario() {
        String cpf = lerTexto("Digite o CPF do funcionario: ");
        Funcionario funcionario = funcionarioController.buscarFuncionarioPorCpf(cpf);

        if (funcionario == null) {
            System.out.println("Funcionario nao encontrado.");
            return;
        }

        System.out.println("\nDados atuais:");
        System.out.println(funcionario);

        String novoNome = lerTexto("\nNovo nome: ");
        double novoSalario = lerDouble("Novo salario: ");

        System.out.println("\n===== NOVA CONTA BANCARIA =====");
        String banco = lerTexto("Banco: ");
        String agencia = lerTexto("Agencia: ");
        String conta = lerTexto("Conta: ");

        boolean atualizado = funcionarioController.atualizarFuncionario(cpf, novoNome, novoSalario, banco, agencia,
                conta);

        if (atualizado) {
            System.out.println("Funcionario atualizado com sucesso!");
        } else {
            System.out.println("Nao foi possivel atualizar.");
        }
    }

    private void removerFuncionario() {
        String cpf = lerTexto("Digite o CPF do funcionario: ");
        Funcionario funcionario = funcionarioController.buscarFuncionarioPorCpf(cpf);

        if (funcionario == null) {
            System.out.println("Funcionario nao encontrado.");
            return;
        }

        System.out.println("\nFuncionario encontrado:");
        System.out.println(funcionario);

        String confirmar = lerTexto("Deseja remover? S/N: ");

        if (confirmar.equalsIgnoreCase("S")) {
            boolean removido = funcionarioController.removerFuncionario(cpf);

            if (removido) {
                System.out.println("Funcionario removido com sucesso!");
            } else {
                System.out.println("Nao foi possivel remover.");
            }
        } else {
            System.out.println("Remocao cancelada.");
        }
    }

    private void realizarPagamento() {
        String cpf = lerTexto("Digite o CPF do funcionario: ");
        PagamentoSalario pagamento = pagamentoController.realizarPagamento(cpf);

        if (pagamento == null) {
            System.out.println("Funcionario nao encontrado.");
            return;
        }

        System.out.println("Pagamento processado:");
        System.out.println(pagamento);
    }

    private void gerarRelatorio() {
        ArrayList<PagamentoSalario> pagamentos = pagamentoController.listarPagamentos();

        if (pagamentos.isEmpty()) {
            System.out.println("Nenhum pagamento registrado.");
            return;
        }

        System.out.println("\n========== RELATORIO DE PAGAMENTOS ==========");

        for (PagamentoSalario pagamento : pagamentos) {
            System.out.println(pagamento);
        }

        System.out.println("---------------------------------------------");
        System.out
                .println("Total pago: R$ " + String.format(Locale.US, "%.2f", pagamentoController.calcularTotalPago()));
    }

    private String lerTexto(String mensagem) {
        String texto;

        do {
            System.out.print(mensagem);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Campo obrigatorio.");
            }
        } while (texto.isEmpty());

        return texto;
    }

    private int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas numeros inteiros.");
            }
        }
    }

    private double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Double.parseDouble(scanner.nextLine().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor numerico valido.");
            }
        }
    }
}
