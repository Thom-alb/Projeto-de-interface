package org.example;
import java.util.List;
import java.util.ArrayList;

public class Pedido {
    private Cliente cliente;
    private List<Produto> produtos;
    private List<Integer> quantidades;
    private double valorTotal;

    public Pedido(Cliente cliente, Carrinho carrinho) {
        this.cliente = cliente;
        this.produtos = new ArrayList<>();
        this.quantidades = new ArrayList<>();
        
        for (int i = 0; i < carrinho.getItensCarrinho().size(); i++) {
            this.produtos.add(carrinho.getItensCarrinho().get(i));
            this.quantidades.add(carrinho.getQuantidades().get(i));
        }

        this.valorTotal = 0.0;
        for (int i = 0; i < produtos.size(); i++) {
            this.valorTotal += produtos.get(i).getValorp() * quantidades.get(i);
        }
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public List<Integer> getQuantidades() {
        return quantidades;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void exibirResumoPedido() {
        System.out.println("=== Pedido do Cliente: " + cliente.getNome() + " ===");
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            int qtd = quantidades.get(i);
            System.out.println((i + 1) + ". " + p.getNomep() + " x " + qtd + " = R$" + (p.getValorp() * qtd));
        }
        System.out.println("Valor Total do Pedido: R$" + valorTotal);
    }
    
}