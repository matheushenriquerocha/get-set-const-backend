import java.time.LocalDate;

public class Funcionario {
    private String nome;
    private int id;
    private double salario;
    private LocalDate dataAdmissao;

    // Construtor
    public Funcionario(String nome, int id, double salario, LocalDate dataAdmissao) {
        this.nome = nome;
        this.id = id;
        setSalario(salario); // Usa o setter para validar o valor inicial
        this.dataAdmissao = dataAdmissao;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getSalario() { return salario; }
    public void setSalario(double salario) {
        if (salario > 0) {
            this.salario = salario;
        } else {
            System.out.println("Erro: O salário deve ser positivo.");
        }
    }

    public LocalDate getDataAdmissao() { return dataAdmissao; }
    public void setDataAdmissao(LocalDate dataAdmissao) { this.dataAdmissao = dataAdmissao; }

    // Métodos para aumento
    public void aumentarSalarioPercentual(double percentual) {
        if (percentual > 0) {
            double aumento = this.salario * (percentual / 100);
            this.salario += aumento;
            System.out.printf("Aumento de %.1f%% aplicado. Novo salário: R$ %.2f%n", percentual, this.salario);
        }
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nome: %s | Salário: R$ %.2f | Admissão: %s", 
                             id, nome, salario, dataAdmissao);
    }

    // Exemplo de uso (Main)
    public static void main(String[] args) {
        Funcionario func = new Funcionario("Carlos Silva", 501, 3000.0, LocalDate.of(2022, 3, 15));
        
        System.out.println(func);
        func.aumentarSalarioPercentual(15.0); // Aumento de 15%
        System.out.println("Dados atualizados: " + func);
    }
}
