public class ValidadorTamanhoMinimo extends Validador {
    public void validar(String login, String senha) {
        if (senha.length() >= 8) { passarAdiante(login, senha); return; }
        System.out.println("  [ERRO] Senha deve ter ao menos 8 caracteres.");
    }
}
