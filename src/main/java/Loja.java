import java.util.ArrayList;

public class Loja implements ICadastro {
    // ATRIBUTOS
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private ArrayList<Produto> estoque;

    // CONSTRUTOR
    public Loja() {
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new ArrayList<>();
    }

    // IMPLEMENTAÇÃO DOS MÉTODOS DA INTERFACE
    @Override
    public void cadastrarCliente(String nome, String cpf,
                                 String rua, String numero, String bairro,
                                 String cidade, String estado, String cep) {
        // CRIAR O OBJETO ENDEREÇO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);

        // CRIAR O OBJETO CLIENTE
        Cliente cliente = new Cliente(nome, cpf, endereco);

        // ADICIONAR O CLIENTE NA LISTA DE CLIENTES
        clientes.add(cliente);

        // MENSAGEM
        System.out.println("Cliente " + nome + " cadastrado com sucesso!");
    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String cargo) {
        Funcionario funcionario = new Funcionario(nome, cpf, cargo);
        funcionarios.add(funcionario);
        System.out.println("Funcionário cadastrado com sucesso!");
    }

    @Override
    public void cadastrarProduto(String nome, double preco, int quantidade) {
        Produto produto = new Produto(nome, preco, quantidade);
        estoque.add(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    @Override
    public void cadastrarVenda(String nomeCliente, String nomeProduto, int quantidade) {
        Venda venda = new Venda(nomeCliente, nomeProduto, quantidade);
        vendas.add(venda);
        System.out.println("Venda registrada com sucesso!");
    }

    // MÉTODO BUSCAR CLIENTE POR CPF
    public Cliente buscarClientePorCpf(String cpf) {
        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        return null;
    }

    // MÉTODO BUSCAR FUNCIONÁRIO POR CPF
    public Funcionario buscarFuncionarioPorCpf(String cpf) {
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                return funcionario;
            }
        }
        return null;
    }
}
