package org.example;

public class ClientePJ extends Cliente {

    private final String cnpj;

    public ClientePJ(String nome, String email, String cnpj) {
        super(nome, email);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    @Override
    public void exibirInfo() {
        System.out.println("--- Cliente PJ ---");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Email: " + email);
        System.out.println("CNPJ: " + cnpj);
    }
}
