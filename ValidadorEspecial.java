public class ValidadorEspecial extends Validador {
    private static final String ESPECIAIS = "@#$%&*";

    public void validar(String login, String senha) {
        for (char c : senha.toCharArray()) {
            if (ESPECIAIS.indexOf(c) >= 0) { passarAdiante(login, senha); return; }
        }
        System.out.println("  [ERRO] Senha deve conter ao menos um caractere especial (@, #, $, %, &, *).");
    }
}
