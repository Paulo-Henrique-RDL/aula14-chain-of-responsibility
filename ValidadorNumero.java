public class ValidadorNumero extends Validador {
    public void validar(String login, String senha) {
        for (char c : senha.toCharArray()) {
            if (Character.isDigit(c)) { passarAdiante(login, senha); return; }
        }
        System.out.println("  [ERRO] Senha deve conter ao menos um numero.");
    }
}
