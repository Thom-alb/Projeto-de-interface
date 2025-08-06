package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Carrinho {

    private ArrayList<Produto> itensCarrinho = new ArrayList<>();
    private ArrayList<Integer> quantidades = new ArrayList<>();
    private double total = 0.0;
public ArrayList<Produto> getItensCarrinho() {
    return itensCarrinho;
}

public ArrayList<Integer> getQuantidades() {
    return quantidades;
}

    public void adicionarAoCarrinho(Scanner dados) {
        Produto.exibirtodos();
        System.out.print("Digite o ID do produto que deseja comprar: ");
        int codigo = dados.nextInt();
        Produto produtoEscolhido = null;

        for (Produto p : Produto.getProdutos()) {
            if (p.getIdp() == codigo) {
                produtoEscolhido = p;
                break;
            }
        }
        if (produtoEscolhido == null) {
            System.out.println("Produto não encontrado!");
            return;
        }
        System.out.print("Digite a quantidade: ");
        int qtd = dados.nextInt();
        if (qtd > produtoEscolhido.getEstoquep()) {
            System.out.println(" Estoque insuficiente!");
            return;
        }
        itensCarrinho.add(produtoEscolhido);
        quantidades.add(qtd);
        total += produtoEscolhido.getValorp() * qtd;
        System.out.println(" Produto adicionado ao carrinho!");
    }

    public void excluirproduto(Scanner dados) {
        for (int i = 0; i < itensCarrinho.size(); i++) {
            Produto p = itensCarrinho.get(i);
            int qtd = quantidades.get(i);
            System.out.println(p.getNomep() + " x " + qtd + " = R$" + (p.getValorp() * qtd));

        }

        System.out.print("Digite o número do item que deseja remover: ");
        int indice = dados.nextInt() - 1;

        if (indice < 0 || indice >= itensCarrinho.size()) {
            System.out.println("Item inválido.");
            return;
        }

        Produto produtoRemovido = itensCarrinho.get(indice);
        int qtdRemovida = quantidades.get(indice);

        produtoRemovido.setEstoquep(produtoRemovido.getEstoquep() + qtdRemovida);
        total -= produtoRemovido.getValorp() * qtdRemovida;
        itensCarrinho.remove(indice);
        quantidades.remove(indice);

        System.out.println("Produto removido do carrinho com sucesso.");
    }

    public void esvaziarCarrinho() {
        itensCarrinho.clear();
        quantidades.clear();
        total = 0.0;
        System.out.println("Carrinho esvaziado com sucesso.");
    }

    public void exibirItens() {
        if (itensCarrinho.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }

        System.out.println("=== Itens no Carrinho ===");
        for (int i = 0; i < itensCarrinho.size(); i++) {
            Produto p = itensCarrinho.get(i);
            int qtd = quantidades.get(i);
            double subtotal = p.getValorp() * qtd;
            System.out.println((i + 1) + ". " + p.getNomep() + " - Quantidade: " + qtd + " - Subtotal: R$" + subtotal);
        }
        System.out.println("Total atual: R$" + total);
    }
     public void finalizarCompra() {
        if (itensCarrinho.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }
        System.out.println("=== Resumo da Compra ===");
        for (int i = 0; i < itensCarrinho.size(); i++) {
            Produto p = itensCarrinho.get(i);
            int qtd = quantidades.get(i);
            System.out.println((i + 1) + ". " + p.getNomep() + " x " + qtd + " = R$" + (p.getValorp() * qtd));
            p.diminuirestoque(qtd);
        }
        System.out.println("TOTAL: R$" + total);
        itensCarrinho.clear();
        quantidades.clear();
        total = 0.0;
   }
}
