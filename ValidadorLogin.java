public class ValidadorLogin extends Validador {
    private static final String[] LOGINS = { "carlos.silva", "ana.souza", "pedro.lima" };

    public void validar(String login, String senha) {
        for (String l : LOGINS) {
            if (l.equals(login)) {
                passarAdiante(login, senha);
                return;
            }
        }
        System.out.println("  [ERRO] Login nao cadastrado no sistema.");
    }
}
