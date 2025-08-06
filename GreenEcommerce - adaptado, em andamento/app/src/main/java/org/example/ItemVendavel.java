package org.example;

public abstract class ItemVendavel {
    protected static int id;
    protected String nome;
    protected double preco;

    public ItemVendavel(String nome, double preco2, int estoque) {
        this.nome = nome;
    }

    public ItemVendavel(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return preco;
    }

    public abstract double getPreco();
}
