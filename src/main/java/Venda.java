import java.time.LocalDateTime;

public class Venda {
    // ATRIBUTOS 
    private Cliente cliente;
    private Funcionario funcionario;
    // ADICIONAR OS PRODUTOS DEPOIS
    private LocalDateTime data;
    private double total;

    // CONSTRUTOR 
    public Venda(Cliente cliente, Funcionario funcionario) {
        this.cliente = cliente; 
        this.funcionario = funcionario;
        // ADICIONAR OS PRODUTOS DEPOIS
        this.data = LocalDateTime.now();
        this.total = 0.0;
    }

    // GETTERS
    public Cliente getCliente() {
        return cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public LocalDateTime getData() {
        return data;
    }

    public double getTotal() {
        return total;
    }

    // SETTER DO TOTAL (caso precise)
    public void setTotal(double total) {
        this.total = total;
    }

    // MÉTODO PARA ADICIONAR VALOR AO TOTAL
    public void adicionarAoTotal(double valor) {
        this.total += valor;
    }
}
