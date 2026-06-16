import controller.FuncionarioController;
import controller.LoginController;
import controller.PagamentoController;
import view.MenuView;

public class Main {
    public static void main(String[] args) {
        LoginController loginController = new LoginController();
        FuncionarioController funcionarioController = new FuncionarioController();
        PagamentoController pagamentoController = new PagamentoController(funcionarioController);

        MenuView menuView = new MenuView(loginController, funcionarioController, pagamentoController);
        menuView.iniciar();
    }
}
