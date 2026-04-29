
interface Autenticavel {
    boolean autenticar(String senha);
}

class Usuario implements Autenticavel {
    private String login;
    private String senhaCadastrada;

    public Usuario(String login, String senha) {
        this.login = login;
        this.senhaCadastrada = senha;
    }

    @Override
    public boolean autenticar(String senhaInformada) {
        return this.senhaCadastrada.equals(senhaInformada);
    }

    public String getLogin() {
        return login;
    }
}

class Gerente implements Autenticavel {
    private String senhaMestra;

    public Gerente(String senha) {
        this.senhaMestra = senha;
    }

    @Override
    public boolean autenticar(String senhaInformada) {
        return senhaInformada.length() > 3 && this.senhaMestra.equals(senhaInformada);
    }
}

public class Main {
    public static void main(String[] args) {
        Autenticavel user = new Usuario("ana_carloina", "12345");
        Autenticavel gerente = new Gerente("admin_root");

        System.out.println("--- Teste de login para o usuário ---");
        boolean userSucesso = user.autenticar("12345");
        System.out.println("Senha '12345' correta? " + (userSucesso ? "Sim" : "Não"));

        System.out.println("\n---- Teste de login para o gerente ----");
        boolean gerenteErro = gerente.autenticar("123"); 
        boolean gerenteSucesso = gerente.autenticar("admin_root");
        
        System.out.println("Senha '123' autorizada? " + (gerenteErro ? "Sim" : "Não"));
        System.out.println("Senha 'admin_root' autorizada? " + (gerenteSucesso ? "Sim" : "Não"));
    }
}