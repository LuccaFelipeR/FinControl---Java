package controller;

import model.Funcionario;
import model.PagamentoSalario;
import repository.PagamentoRepository;

import java.util.ArrayList;

public class PagamentoController {
    private ArrayList<PagamentoSalario> pagamentos;
    private PagamentoRepository repository;
    private FuncionarioController funcionarioController;

    public PagamentoController(FuncionarioController funcionarioController) {
        this.funcionarioController = funcionarioController;
        repository = new PagamentoRepository();
        pagamentos = repository.carregar();
    }

    public PagamentoSalario realizarPagamento(String cpf) {
        Funcionario funcionario = funcionarioController.buscarFuncionarioPorCpf(cpf);

        if (funcionario == null) {
            return null;
        }

        PagamentoSalario pagamento = new PagamentoSalario(funcionario);
        pagamento.realizarPagamento(funcionario);
        pagamentos.add(pagamento);

        repository.salvar(pagamentos);
        funcionarioController.salvar();

        return pagamento;
    }

    public ArrayList<PagamentoSalario> listarPagamentos() {
        return pagamentos;
    }

    public double calcularTotalPago() {
        double total = 0.0;

        for (PagamentoSalario pagamento : pagamentos) {
            if (pagamento.getStatus().equalsIgnoreCase("PAGO")) {
                total += pagamento.getValor();
            }
        }

        return total;
    }
}
