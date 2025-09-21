import Cliente.Cliente;
import Funcionario.Funcionario;
import Produto.Produto;
import Venda.Venda;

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

        //iniciando uma venda

        System.out.println("\n\n----------------Iniciando uma Venda----------------");
        Venda venda1 = new Venda(cliente1);

        venda1.adicionarProduto(p1,3);
        venda1.adicionarProduto(p2,2);
        venda1.finalizarVenda();

        // --- VERIFICANDO O ESTOQUE FINAL ---
        System.out.println("\n\n--- Estoque Final Pós-Venda ---");
        p1.exibirDetalhesProduto();
        p2.exibirDetalhesProduto();

    }
}
