package Venda;

import Cliente.Cliente;
import Produto.Produto;

import java.util.ArrayList;
import java.util.List;

public class Venda {
    private Cliente cliente;
    private List<Produto> produtos;
    private double valorTotal;

    public Venda(Cliente cliente) {
        this.cliente = cliente;
        this.produtos = new ArrayList<>();
        this.valorTotal = 0.0;
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        // Verifica se há estoque suficiente do produto
        if (produto.getQuantidadeEmEstoque() >= quantidade) {
            // Adiciona o produto à lista da venda (simulando um carrinho)
            for (int i = 0; i < quantidade; i++) {
                this.produtos.add(produto);
            }

            // Atualiza o estoque do produto
            produto.removerEstoque(quantidade);

            System.out.println(quantidade + "x '" + produto.getNome() + "' adicionado(s) à venda.");
        } else {
            System.out.println("Não foi possível adicionar '" + produto.getNome() + "'. Estoque insuficiente: " + produto.getQuantidadeEmEstoque() + " disponível(is).");
        }
    }
    public void calcularTotal() {
        this.valorTotal = 0.0; // Reseta o valor para não somar duas vezes
        for (Produto p : this.produtos) { // "for-each": para cada Produto p na lista produtos
            this.valorTotal += p.getPreco();
        }
    }
    public void finalizarVenda() {
        // Primeiro, calcula o valor total
        calcularTotal();

        System.out.println("\n========= RECIBO DA VENDA =========");
        System.out.println("Cliente: " + this.cliente.getNome());
        System.out.println("CPF: " + this.cliente.getCpf());
        System.out.println("\n--- Produtos Comprados ---");

        // Para evitar listar produtos repetidos, vamos contar as quantidades
        // (Esta é uma lógica um pouco mais avançada, ótima para os alunos pensarem)
        List<Produto> produtosUnicos = new ArrayList<>();
        for (Produto p : this.produtos) {
            if (!produtosUnicos.contains(p)) {
                produtosUnicos.add(p);
            }
        }

        for (Produto pUnico : produtosUnicos) {
            int quantidade = 0;
            for (Produto pComprado : this.produtos) {
                if (pUnico.equals(pComprado)) {
                    quantidade++;
                }
            }
            System.out.println(quantidade + "x " + pUnico.getNome() + " (R$ " + String.format("%.2f", pUnico.getPreco()) + ")");
        }

        System.out.println("-----------------------------------");
        System.out.println("VALOR TOTAL: R$ " + String.format("%.2f", this.valorTotal));
        System.out.println("===================================");
    }

}
