package controller;

import repository.LoginRepository;

public class LoginController {
    private String usuario;
    private String senha;
    private LoginRepository repository;

    public LoginController() {
        repository = new LoginRepository();
        String[] login = repository.carregarLogin();
        usuario = login[0];
        senha = login[1];
    }

    public boolean autenticar(String usuarioDigitado, String senhaDigitada) {
        return usuario.equals(usuarioDigitado) && senha.equals(senhaDigitada);
    }

    public void alterarSenha(String novaSenha) {
    this.senha = novaSenha;
    repository.salvarLogin(usuario, senha);
    }

    public String getUsuario() {
        return usuario;
    }
}
