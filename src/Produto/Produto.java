package Produto;

public class Produto {
    private String nome;
    private String codigo;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, String codigo, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.codigo = codigo;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    //metodos personalizados
    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0){
            this.quantidadeEmEstoque += quantidade;
            System.out.println("Estoque adicionado com sucesso!");
        }else {
            System.out.println("Quantidade Inválida!");
        }
    }
    public void removerEstoque(int quantidade) {
        if (quantidade > 0 && this.quantidadeEmEstoque >= quantidade){
            this.quantidadeEmEstoque -= quantidade;
            System.out.println("Estoque removido com sucesso!");
        }else if (this.quantidadeEmEstoque < quantidade){
            System.out.println("Erro: A quantidade deve ser maior que zero");
        }else {
            System.out.println("Estoque insuficiente");
        }
    }
    public void exibirDetalhesProduto(){
        System.out.println("------------------------");
        System.out.println("Produto: " + this.nome);
        System.out.println("Codigo: " + this.codigo);
        System.out.println("Quantidade: " + this.quantidadeEmEstoque);
        System.out.println("Preço: " + this.preco);
        System.out.println("-------------------------\n");
    }
}
