import java.util.HashMap;

public class Estoque {
    private HashMap<Camiseta, Integer> camisetas;

    public Estoque() {
        camisetas = new HashMap<>();
    }

    public void adicionarCamiseta(Camiseta camiseta, int quantidade) {
        int atual = camisetas.getOrDefault(camiseta, 0);
        camisetas.put(camiseta, atual + quantidade);
    }

    public boolean removerCamiseta(Camiseta camiseta, int quantidade) {
        if (camisetas.containsKey(camiseta) && camisetas.get(camiseta) >= quantidade) {
            camisetas.put(camiseta, camisetas.get(camiseta) - quantidade);
            return true;
        }
        return false;
    }

    public void listarEstoque() {
        if (camisetas.isEmpty()) {
            System.out.println("Estoque vazio.");
        } else {
            for (Camiseta camiseta : camisetas.keySet()) {
                System.out.println(camiseta.exibirDetalhes() + " | Quantidade: " + camisetas.get(camiseta));
            }
        }
    }
}
