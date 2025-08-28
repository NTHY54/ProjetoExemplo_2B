import java.util.Scanner;

public class ProjetoExemplo_2B {

    public static void main(String[] args) {
      loja loja = new loja();
        int opcao;
        do {exibirMenu();           
            opcao = scaner.nextByte().Line
              
            switch (opcao) {
                case 1:
                    Cliente cliente = cadastrarCliente(scanner);
                    loja.cadastrarCliente(cliente);  // <<< Aqui aparece loja.cadastrarCliente
                    System.out.println("Cliente cadastrado com sucesso!\n");
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.\n");
            }
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("=== Menu da loja de roupa ===");
        System.out.println("1 – Cadastrar Cliente");
        System.out.println("2 – Cadastrar Funcionário");
        System.out.println("3 – Cadastrar Produto");
        System.out.println("4 – Registrar Venda");
        System.out.println("5 – Buscar Cliente por CPF");
        System.out.println("6 – Buscar Funcionário por CPF");
        System.out.println("7 – Repor Estoque");
        System.out.println("0 – Sair");
    }

    private static Endereco coletarDadoEndereco(Scanner scanner) {
        System.out.print("Rua: ");
        String rua = scanner.nextLine();

        System.out.print("Número: ");
        String numero = scanner.nextLine();

        System.out.print("Bairro: ");
        String bairro = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.print("Estado: ");
        String estado = scanner.nextLine();

        System.out.print("CEP: ");
        String cep = scanner.nextLine();

        return new Endereco(rua, numero, bairro, cidade, estado, cep);
    }

    private static Cliente cadastrarCliente(Scanner scanner) {
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();

        System.out.print("CPF do cliente: ");
        String cpf = scanner.nextLine();

        Endereco endereco = coletarDadoEndereco(scanner);

        return new Cliente(nome, cpf, endereco);
    }
}

// Classe Loja
class Loja {
    private ArrayList<Cliente> clientes;

    public Loja() {
        this.clientes = new ArrayList<>();
    }

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public Cliente buscarClientePorCpf(String cpf) {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }
}

// Classe Endereco
class Endereco {
    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    public Endereco(String rua, String numero, String bairro, String cidade, String estado, String cep) {
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    public String toString() {
        return rua + ", " + numero + " - " + bairro + ", " + cidade + " - " + estado + ", CEP: " + cep;
    }
}

// Classe Cliente
class Cliente {
    private String nome;
    private String cpf;
    private Endereco endereco;

    public Cliente(String nome, String cpf, Endereco endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public String toString() {
        return "Nome: " + nome + "\nCPF: " + cpf + "\nEndereço: " + endereco.toString();
    }
}

}
private static void cadastraFuncionario(Loja loja) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Cadastro do Funcionário");

    System.out.print("Nome: ");
    String nome = scanner.nextLine();

    System.out.print("CPF: ");
    String cpf = scanner.nextLine();

    Endereco endereco = coletaDadosEndereco();

    System.out.print("Cargo: ");
    String cargo = scanner.nextLine();

    System.out.print("Salário: ");
    double salario = scanner.nextDouble();
    scanner.nextLine(); 

    loja.cadastrarFuncionario(
        nome,
        cpf,
        endereco.getRua(),
        endereco.getNumero(),
        endereco.getBairro(),
        endereco.getCidade(),
        endereco.getEstado(),
        cargo,
        salario
    );
}

private static void cadastreCamiseta(Loja loja) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cadastro da Camiseta
        System.out.println("Código:");
        String codigo = scanner.nextLine
        System.out.println("Tamanho (P, M, G, GG):");
        String tamanho = scanner.nextLine
        System.out.println("Cor:");
        String cor = scanner.nextLi
        System.out.println("Preço:");
        double preco = scanner.nextDouble
        System.out.println("Quantidade:");
        int quantidade = scanner.nextInt();
        // Consome a quebra de linha restante após o nextInt() para evitar problemas
        scanner.nextLine();
        // Chama o método para cadastrar a camiseta na loja
        // Esta linha assume que existe um método "cadastrarCamiseta" na sua classe Loja
        loja.cadastrarCamiseta(codigo, tamanho, cor, preco, quantidade);
        
        System.out.println("Camiseta cadastrada com sucesso!");
    }
} 
private static void resposEstoqueCamiseta(Loja loja) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Reposição de Estoque - Camiseta");
    System.out.print("Nome da camiseta: ");
    String nome = scanner.nextLine();
    System.out.print("Quantidade a repor: ");
    int qtd = scanner.nextInt();
    scanner.nextLine(); // limpa buffer
    loja.reporEstoqueCamiseta(nome, qtd);
}

  private static void resposEstoqueCamiseta(Loja)
    System.out.println("Reposição de Estoque - Camiseta");
    System.out.print("Nome da camiseta: ");
    String modelo = scanner.nextLine();
    System.out.print("Quantidade a repor: ");
    int quantidade = scanner.nextInt();
    scanner.nextLine(); 
    loja.reporEstoqueCamiseta(nome , qtd);
}
private static void reporEstoqueCalca(Loja loja) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Reposição de Estoque - Calça");
    System.out.print("Modelo da calça: ");
    String modelo = scanner.nextLine();
    System.out.print("Quantidade a adicionar: ");
    int quantidade = scanner.nextInt();
    scanner.nextLine(); 
}
private static void realizarVenda(Loja loja) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Realizar Nova venda");
    System.out.print("CPF do Cliente: ");
    String cpfCliente = scanner.nextLine();
    System.out.print("Produto: ");
    String produto = scanner.nextLine();
    System.out.print("Quantidade: ");
    int quantidade = scanner.nextInt();
    scanner.nextLine(); // limpa buffer
    loja.realizarVenda(cpfCliente, produto, quantidade);
}

System.out.print("CPF do fucionario:")
String cpfFucionario = scanner.nextLiine();
Fucionario fucionario = loja .
buscarfucionarioProCpf(cpfFucionario);
      if (fucionario==null){
        System.out.println("Erro: fucionario com CPF +cpfucionario""não encomtrado")
return;

Venda venda = new venda (cliente, funcionario);

do 

System.out.print("Nome da Camiseta: ");
String nomeCamiseta = scanner.nextLine();
Camiseta camiseta = loja.buscarCamisetaPorNome(nomeCamiseta);
if (camiseta != null) {
    System.out.print("Digite a quantidade: ");
    int qtd = scanner.nextInt();
    scanner.nextLine(); 
    venda.adicionarCamiseta(camiseta, qtd);
} else {
    System.out.println("Erro: Camiseta não encontrada no estoque.");
}
 
System.out.print("Nome da Calça: ");
String nomeCalca = scanner.nextLine();
Calca calca = loja.buscarCalcaPorNome(nomeCalca);
if (calca != null) {
    System.out.print("Digite a quantidade: ");
    int qtd = scanner.nextInt();
    scanner.nextLine(); // consumir quebra de linha
    venda.adicionarCalca(calca, qtd);
} else {
    System.out.println("Erro: Calça não encontrada no estoque.");
}

else {
    System.out.println("Erro: Calça não encontrada no estoque.");
}

