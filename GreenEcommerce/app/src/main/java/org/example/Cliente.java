package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Cliente {

    private int idc;
    private String nomec;
    private String email;
    private Carrinho carrinho;

    private static ArrayList<Cliente> clientes = new ArrayList<>();

    public Cliente(String nomec, String email) {
        this.idc = clientes.size() + 1;
        this.nomec = nomec;
        this.email = email;
        this.carrinho = new Carrinho();
        clientes.add(this);
    }

    public Carrinho getCarrinho() {
        return carrinho;
    }

    public int getIdc() {
        return idc;
    }

    public static Cliente getClienteById(int id) {
        for (Cliente c : clientes) {
            if (c.getIdc() == id) {
                return c;
            }
        }
        return null;
    }

    public void exibirum() {
        System.out.println("--- Cliente " + idc + " ---");
        System.out.println("ID: " + idc);
        System.out.println("Nome: " + nomec);
        System.out.println("email: " + email);
    }

    public static void exibirclientes() {
        for (int j = 0; j < clientes.size(); j++) {
            Cliente adcc = clientes.get(j);
            adcc.exibirum();
            System.out.println();
        }
    }

    public static void adcionarcliente(Scanner dados) {
        System.out.print("Insira seu nome completo: ");
        dados.nextLine();
        String nomec = dados.nextLine();
        System.out.print("Insira seu email: ");
        String email = dados.nextLine();
        Cliente adcc = new Cliente(nomec, email);
        System.out.println("Cadrastro de cliente realizado com sucesso!");
        adcc.exibirum();
    }

    public String getNome() {
       return nomec;
    }
}
