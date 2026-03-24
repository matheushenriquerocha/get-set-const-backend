public final class Produto {
    private String nome;
    private  double preco;
    private  int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        setPreco(preco);
        setQuantidade(quantidade);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Erro: O preço não pode ser negativo.");
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
            System.out.println("Erro: A quantidade não pode ser negativa.");
        }
    }

    public void adicionarEstoque(int unidades) {
        if (unidades > 0) {
            this.quantidade += unidades;
            System.out.println(unidades + " unidades adicionadas. Total: " + this.quantidade);
        }
    }

    public void removerEstoque(int unidades) {
        if (unidades > 0 && unidades <= this.quantidade) {
            this.quantidade -= unidades;
            System.out.println(unidades + " unidades removidas. Restante: " + this.quantidade);
        } else {
            System.out.println("Erro: Quantidade insuficiente ou inválida.");
        }
    }

    public void atualiazarPreco(double novoPreco) {
        setPreco(novoPreco);
    }

    @Override
    public String toString() {
        return String.format("Produto: %s | Preço: R$ %.2f | Estoque: %d", nome, preco, quantidade);
    }

    public static void main(String[] args) {
        Produto p1 = new Produto("Monitor Gamer", 1200.00, 10);

        System.out.println(p1);
        p1.adicionarEstoque(5);
        p1.removerEstoque(3);
        p1.atualiazarPreco(1150.90);

        System.out.println(p1);
    }
}
