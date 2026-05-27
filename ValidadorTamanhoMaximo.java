public class ValidadorTamanhoMaximo extends Validador {
    public void validar(String login, String senha) {
        if (senha.length() <= 16) { passarAdiante(login, senha); return; }
        System.out.println("  [ERRO] Senha nao pode ter mais de 16 caracteres.");
    }
}
