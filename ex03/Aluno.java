package ex03;

public class Aluno {
    private String nome;
    private int idade;
    private String matricula;
    private double notaMedia;

    // Construtor
    public Aluno(String nome, int idade, String matricula, double notaMedia) {
        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.notaMedia = notaMedia;
    }

    // --- GETTERS E SETTERS (Obrigatórios para o main funcionar) ---
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public double getNotaMedia() { return notaMedia; }
    public void setNotaMedia(double notaMedia) { this.notaMedia = notaMedia; }

    // Método para imprimir os dados
    public void exibirInformacoes() {
        System.out.println("--- Dados do Aluno ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade);
        System.out.println("Matrícula: " + this.matricula);
        System.out.println("Média: " + this.notaMedia);
        System.out.println("----------------------");
    }

    // Método principal para rodar o código
    public static void main(String[] args) {
        // 1. Criando o aluno
        Aluno aluno1 = new Aluno("João Silva", 20, "2023001", 8.5);

        // 2. Exibindo os dados iniciais
        aluno1.exibirInformacoes();

        // 3. Alterando a idade (agora o método existe!)
        aluno1.setIdade(21);
        
        // 4. Printando a mudança usando o getNome e getIdade
        System.out.println("Nova idade de " + aluno1.getNome() + ": " + aluno1.getIdade());
    }
}
