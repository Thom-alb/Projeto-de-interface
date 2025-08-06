package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public abstract class Cliente {

    protected final int id;
    protected final String nome;
    protected final String email;
    protected final Carrinho carrinho;

    private static final ArrayList<Cliente> clientes = new ArrayList<>();
    private static int contador = 1;

    public Cliente(String nome, String email) {
        this.id = contador++;
        this.nome = nome;
        this.email = email;
        this.carrinho = new Carrinho();
        clientes.add(this);
    }

    public static ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public static Cliente getClienteById(int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public static void exibirclientes() {
        System.out.println("\n--- Lista de Clientes ---");
        for (Cliente cliente : clientes) {
            cliente.exibirInfo();
            System.out.println();
        }
    }

    public static void adicionarCliente(Scanner dados) {
        System.out.println("\n--- Cadastrar Cliente ---");
        dados.nextLine(); 
        System.out.print("Nome completo: ");
        String nome = dados.nextLine();
        System.out.print("Email: ");
        String email = dados.nextLine();

        System.out.print("Tipo (PF para Pessoa Física, PJ para Pessoa Jurídica): ");
        String tipo = dados.nextLine().trim().toUpperCase();

        switch (tipo) {
            case "PF" -> {
                System.out.print("CPF: ");
                String cpf = dados.nextLine();
                new ClientePF(nome, email, cpf);
                System.out.println("Cliente PF cadastrado com sucesso.");
            }
            case "PJ" -> {
                System.out.print("CNPJ: ");
                String cnpj = dados.nextLine();
                new ClientePJ(nome, email, cnpj);
                System.out.println("Cliente PJ cadastrado com sucesso.");
            }
            default -> System.out.println("Tipo inválido. Use apenas PF ou PJ.");
        }
    }

    public abstract void exibirInfo();

    public Carrinho getCarrinho() {
        return carrinho;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
