public class PainelMedico {
    private  String nome;
    private double preco;
    private final String tipo;

    public PainelMedico(String nome, double preco, String tipo) {
        this.nome = nome;
        this.preco = preco;
        this.tipo = tipo;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public String getTipo() { return tipo; }

    @Override
    public String toString() {
        return String.format("[%s] Nome: %-15s | Preço: R$ %.2f", tipo, nome, preco);
    }
}