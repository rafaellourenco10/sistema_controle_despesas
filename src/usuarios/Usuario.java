package usuarios;

public class Usuario {

    private int id;
    private String login;
    private String senhaHash;

    public Usuario(int id, String login, String senha) {
        this.id = id;
        this.login = login;
        this.senhaHash = Criptografia.sha256(senha);
    }

    @Override
    public String toString() {
        return id + ";" + login + ";" + senhaHash;
    }
}
