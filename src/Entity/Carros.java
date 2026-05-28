package Entity;

public class Carros {

    String nome;
    double preco;
    public static int quantidade;

    public Carros(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " preco: " + preco;
    }
}
