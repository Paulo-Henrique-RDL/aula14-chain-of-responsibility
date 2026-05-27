public class ValidadorConsecutivos extends Validador {
    public void validar(String login, String senha) {
        for (int i = 0; i <= senha.length() - 3; i++) {
            char c1 = senha.charAt(i);
            char c2 = senha.charAt(i + 1);
            char c3 = senha.charAt(i + 2);
            if (Character.isDigit(c1) && Character.isDigit(c2) && Character.isDigit(c3)
                    && c2 == c1 + 1 && c3 == c2 + 1) {
                System.out.println("  [ERRO] Senha nao pode conter 3 numeros consecutivos em sequencia (ex: 123, 456).");
                return;
            }
        }
        passarAdiante(login, senha);
    }
}
