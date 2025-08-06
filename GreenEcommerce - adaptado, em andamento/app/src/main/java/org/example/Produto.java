package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Produto extends ItemVendavel {

    private static final ArrayList<Produto> produtos = new ArrayList<>();

    public Produto(String nome, double preco, int estoque) {
        super(nome, preco, estoque);
        produtos.add(this);
    }

    public static void adicionarProduto(Scanner dados) {
        dados.nextLine();
        System.out.print("Nome do Produto: ");
        String nome = dados.nextLine();
        System.out.print("Preço: ");
        double preco = dados.nextDouble();
        System.out.print("Quantidade em estoque: ");
        int estoque = dados.nextInt();

        new Produto(nome, preco, estoque);
        System.out.println("Produto cadastrado com sucesso!");
    }

    public static void exibirtodos() {
        System.out.println("--- Produtos ---");
        for (Produto p : produtos) {
            System.out.println("ID: " + p.getId());
            System.out.println("Nome: " + p.getNome());
            System.out.printf("Preço: R$ %.2f\n", p.getPrecoComDesconto());
            System.out.println("Estoque: " + p.getEstoquep());
            System.out.println("---------------------");
        }
    }

    public static Produto getProdutosporid() {
        for (Produto p : produtos) {
            if (p.getId() == id) return p;
        }
        return null;
    }
    @Override
    public double getPreco() {
    return preco;
    }

   
    public String getDescricao() {
        return "Produto: " + nome;
    }

    public double getPrecoComDesconto() {
        return preco;
    }
private int estoque;
private static int contador = 1;

public int getEstoquep() {
    return estoque;
}

public void setEstoquep(int estoque) {
    this.estoque = estoque;
}

public void diminuirestoque(int quantidade) {
    this.estoque -= quantidade;
}

}
