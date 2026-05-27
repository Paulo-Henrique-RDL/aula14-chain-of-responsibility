public class Main {

    static Validador construirCadeia() {
        Validador login       = new ValidadorLogin();
        Validador maiusculo   = new ValidadorMaiusculo();
        Validador minusculo   = new ValidadorMinusculo();
        Validador especial    = new ValidadorEspecial();
        Validador numero      = new ValidadorNumero();
        Validador consecutivo = new ValidadorConsecutivos();
        Validador minimo      = new ValidadorTamanhoMinimo();
        Validador maximo      = new ValidadorTamanhoMaximo();
        Validador sucesso     = new ValidadorSucesso();

        login.setProximo(maiusculo)
             .setProximo(minusculo)
             .setProximo(especial)
             .setProximo(numero)
             .setProximo(consecutivo)
             .setProximo(minimo)
             .setProximo(maximo)
             .setProximo(sucesso);

        return login;
    }

    static void testar(String login, String senha) {
        System.out.println("----------------------------------------");
        System.out.printf("  Login : %s%n", login);
        System.out.printf("  Senha : %s%n", senha);
        construirCadeia().validar(login, senha);
    }

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     SISTEMA DE VALIDACAO DE ACESSO     ");
        System.out.println("========================================");

        testar("joao.ninguem",  "Segura1@");
        testar("carlos.silva",  "semnum@");
        testar("ana.souza",     "SEMMINUSCULO1@");
        testar("pedro.lima",    "semaiusculo1@");
        testar("carlos.silva",  "SemEspecial1");
        testar("ana.souza",     "SemNumero@");
        testar("pedro.lima",    "Ab123&xx");
        testar("carlos.silva",  "Abc@7");
        testar("ana.souza",     "Ab@5xxxxxxxxxxxxxxxxxxxxxx");
        testar("pedro.lima",    "Segura9@ok");

        System.out.println("========================================");
    }
}
