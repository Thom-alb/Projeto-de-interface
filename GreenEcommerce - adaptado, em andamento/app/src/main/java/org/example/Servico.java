package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Servico extends ItemVendavel {
    private double precoPorHora;
    private double horas;
    private static int contador = 1;

    private static final ArrayList<Servico> servicos = new ArrayList<>();

    public Servico(String nome, double precoPorHora, double horas) {
        super(nome, horas, contador);
        this.precoPorHora = precoPorHora;
        this.horas = horas;
        this.id = contador++;
        servicos.add(this);
    }

    @Override
    public double getPreco() {
        return precoPorHora * horas;
    }

    public static void exibirTodos() {
        for (Servico s : servicos) {
            s.exibirDetalhes();
        }
    }

    public static ArrayList<Servico> getServicos() {
        return servicos;
    }

    public void exibirDetalhes() {
        System.out.println("--- Serviço " + id + " ---");
        System.out.println("Nome: " + nome);
        System.out.println("Preço por hora: R$" + precoPorHora);
        System.out.println("Horas: " + horas);
        System.out.println("Preço total: R$" + getPreco());
    }

    public static void adicionarServico(Scanner dados) {
        System.out.println("Nome: ");
        String nome =dados.nextLine();
        System.out.println("Preço por hora: R$" );
        double precoPorHora = dados.nextDouble();
        System.out.println("Horas: " );
        double horas = dados.nextDouble();
        
    }
}
