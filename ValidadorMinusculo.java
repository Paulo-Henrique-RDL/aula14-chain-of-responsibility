public class ValidadorMinusculo extends Validador {
    public void validar(String login, String senha) {
        for (char c : senha.toCharArray()) {
            if (Character.isLowerCase(c)) { passarAdiante(login, senha); return; }
        }
        System.out.println("  [ERRO] Senha deve conter ao menos um caractere minusculo.");
    }
}
