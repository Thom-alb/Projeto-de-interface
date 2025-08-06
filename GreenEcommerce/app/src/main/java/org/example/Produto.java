package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Produto {

    private int idp;
    private String nomep;
    private double valorp;
    private int estoquep;
    private static ArrayList<Produto> produtos = new ArrayList<>();
    private static int totalp = 0;

    public void addProduto(Produto adcp) {
        produtos.add(adcp);
    }

    public void diminuirestoque(int qtd) {
        estoquep--;
    }

    public Produto(String nomep, double valorp, int estoquep) {
        this.idp = produtos.size() + 1;
        this.nomep = nomep;
        this.valorp = valorp;
        this.estoquep = estoquep;
        this.addProduto(this);
        totalp++;
    }

    public static void adcionarproduto(Scanner dados) {
        System.out.print("insira o nome do produto: ");
        dados.nextLine();
        String nomep = dados.nextLine();
        System.out.print("Insira o valor do produto: ");
        double valorp = dados.nextDouble();
        System.out.print("Insira a quantidade desse produto no estoque: ");
        int estoquep = dados.nextInt();
        Produto adcp = new Produto(nomep, valorp, estoquep);
        System.out.println("Produto criado com sucesso!");
    }

    public static ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public int getIdp() {
        return idp;
    }

    public String getNomep() {
        return nomep;
    }

    public void setNomep(String nomep) {
        this.nomep = nomep;
    }

    public double getValorp() {
        return valorp;
    }

    public void setValorp(double valorp) {
        this.valorp = valorp;
    }

    public int getEstoquep() {
        return estoquep;
    }

    public void setEstoquep(int estoquep) {
        this.estoquep = estoquep;
    }

    public void exibirdetalhesp() {
        System.out.println("--- Produto " + idp + " ---");
        System.out.println("Nome: " + nomep);
        System.out.println("Preço: R$ " + valorp);
        System.out.println("Em estoque: " + estoquep);
    }

    public static void exibirtodos() {
        System.out.println("--- Todos os produtos ---");
        for (int i = 0; i < produtos.size(); i++) {
            Produto adcp = produtos.get(i);
            adcp.exibirdetalhesp();
            System.out.println();
        }
    }
}
