public class Produto {
    private String nome;
    private double preco;
    private String tamanho;

    public Produto(String nome, double preco, String tamanho) {
        this.nome = nome;
        this.preco = preco;
        this.tamanho = tamanho;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public String exibirDetalhes() {
        return "Produto: " + nome + " | Preço: R$ " + preco + " | Tamanho: " + tamanho;
    }
}

