import java.util.ArrayList;

public class Usuario {
    private final String nome;
    private final String email;
    private final String senha;
    private final String tipo;
    private final String cpf;
    private final ArrayList<PainelMedico> servicosAgendados = new ArrayList<>();

    public Usuario(String nome, String email, String senha, String tipo, String cpf) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.tipo = tipo;
        this.cpf = cpf;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }
    public String getTipo() { return tipo; }
    public String getCpf() { return cpf; }

    public ArrayList<PainelMedico> getServicosAgendados() {
        return servicosAgendados;
    }
}