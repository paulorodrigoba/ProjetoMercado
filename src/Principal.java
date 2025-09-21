import Cliente.Cliente;
import Funcionario.Funcionario;
import Produto.Produto;

public class Principal {
    public static void main(String[] args) {
        //criando objetos
        System.out.println("Criando o primeiro Cliente...");
        Cliente cliente1 = new Cliente("Italo Nazaré",
                "123.123.321-12","italo.naza@fametro.edu.br",40);

        System.out.println("Criando o segundo Cliente...");
        Cliente cliente2 = new Cliente("Ana Vitória", "654.234.123-23",
                "ana.vitoria@fametro.edu.br",22);

        System.out.println("Exibindo dados do Cliente 1");
        cliente1.exibirDados();

        System.out.println("\n\nExibindo dados do Cliente 2");
        cliente2.exibirDados();

        Funcionario funcionario = new Funcionario("Paulo", "123.556.667-34", 7000, "Gerente do Cabaré");
        funcionario.exibirDados();


        Produto p1 = new Produto("Arroz Cassarola 1kg",
                "ARZ001", 5.60, 10);
        Produto p2 = new Produto("Oleo de Soja (900ml)","OLS002",
                10.00, 30);

        p1.exibirDetalhesProduto();
        p2.exibirDetalhesProduto();
        System.out.println("-------------------\n\n");
        p1.adicionarEstoque(300);
        p2.adicionarEstoque(100);
        System.out.println("\n---------------------\n\n");
        p1.exibirDetalhesProduto();
        p2.exibirDetalhesProduto();
        p1.removerEstoque(30);
        p2.removerEstoque(100);
        System.out.println("\n\n---------------");
        p1.exibirDetalhesProduto();
        p2.exibirDetalhesProduto();

    }
}
