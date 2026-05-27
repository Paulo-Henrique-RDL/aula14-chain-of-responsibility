public abstract class Validador {
    private Validador proximo;

    public Validador setProximo(Validador proximo) {
        this.proximo = proximo;
        return proximo;
    }

    protected void passarAdiante(String login, String senha) {
        if (proximo != null) proximo.validar(login, senha);
    }

    public abstract void validar(String login, String senha);
}
