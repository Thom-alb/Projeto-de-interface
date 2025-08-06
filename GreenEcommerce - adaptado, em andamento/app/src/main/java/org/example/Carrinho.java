package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Carrinho {

    private final ArrayList<ItemVendavel> itensCarrinho = new ArrayList<>();
    private final ArrayList<Integer> quantidades = new ArrayList<>();

    public ArrayList<ItemVendavel> getItensCarrinho() {
        return itensCarrinho;
    }

    public ArrayList<Integer> getQuantidades() {
        return quantidades;
    }

    public void adicionarAoCarrinho(Scanner dados) {
        System.out.println("\n--- Produtos Disponíveis ---");
        Produto.exibirtodos();

        System.out.println("\n--- Serviços Disponíveis ---");
        Servico.exibirTodos();

        System.out.print("Digite o ID do item que deseja comprar: ");
        int codigo = dados.nextInt();

        ItemVendavel itemEscolhido = buscarItemPorId(codigo);

        if (itemEscolhido == null) {
            System.out.println("Item não encontrado!");
            return;
        }

        if (itemEscolhido instanceof Produto produto) {
            System.out.print("Digite a quantidade: ");
            int qtd = dados.nextInt();

            if (qtd > produto.getEstoquep()) {
                System.out.println("Estoque insuficiente!");
                return;
            }

            produto.diminuirestoque(qtd);
            itensCarrinho.add(produto);
            quantidades.add(qtd);
        } else {
            itensCarrinho.add(itemEscolhido);
            quantidades.add(1);
        }

        System.out.println("Item adicionado ao carrinho!");
    }

    private ItemVendavel buscarItemPorId(int id) {
        for (Produto p : Produto.getProdutosporid()) {
            if (p.getId() == id) return p;
        }
        for (Servico s : Servico.getServicos()) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    public void excluirproduto(Scanner dados) {
        if (itensCarrinho.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }

        exibirItens();

        System.out.print("Digite o número do item que deseja remover: ");
        int indice = dados.nextInt() - 1;

        if (indice < 0 || indice >= itensCarrinho.size()) {
            System.out.println("Item inválido.");
            return;
        }

        ItemVendavel item = itensCarrinho.get(indice);
        int qtd = quantidades.get(indice);

        if (item instanceof Produto produto) {
            produto.setEstoquep(produto.getEstoquep() + qtd);
        }

        itensCarrinho.remove(indice);
        quantidades.remove(indice);

        System.out.println("Item removido do carrinho.");
    }

    public void esvaziarCarrinho() {
        for (int i = 0; i < itensCarrinho.size(); i++) {
            ItemVendavel item = itensCarrinho.get(i);
            int qtd = quantidades.get(i);

            if (item instanceof Produto produto) {
                produto.setEstoquep(produto.getEstoquep() + qtd);
            }
        }

        itensCarrinho.clear();
        quantidades.clear();

        System.out.println("Carrinho esvaziado.");
    }

    public void exibirItens() {
        if (itensCarrinho.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }

        System.out.println("=== Itens no Carrinho ===");
        for (int i = 0; i < itensCarrinho.size(); i++) {
            ItemVendavel item = itensCarrinho.get(i);
            int qtd = quantidades.get(i);
            double subtotal = item.getPreco() * qtd;
            System.out.print("Quantidade: " + i + 1 + item.getNome() + " Subtotal: " + qtd + subtotal);
        }

        System.out.print("Total atual: " + calcularTotal());
    }

    public void finalizarCompra() {
        if (itensCarrinho.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }

        System.out.println("=== Resumo da Compra ===");
        for (int i = 0; i < itensCarrinho.size(); i++) {
            ItemVendavel item = itensCarrinho.get(i);
            int qtd = quantidades.get(i);
            System.out.print(i + 1 + item.getNome() + qtd + item.getPreco() * qtd);
        }

        System.out.print("TOTAL: " + calcularTotal());

        itensCarrinho.clear();
        quantidades.clear();
    }

    public double calcularTotal() {
        double total = 0.0;
        for (int i = 0; i < itensCarrinho.size(); i++) {
            total += itensCarrinho.get(i).getPreco() * quantidades.get(i);
        }
        return total;
    }
}
