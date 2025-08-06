package org.example;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Produto produto1 = new Produto("Notebook", 2500.00, 15);
        Produto produto2 = new Produto("Celular", 15000.00, 15);
        Produto produto3 = new Produto("Fone", 320, 50);
        System.out.println("Bem-vindo ao GreenEcommerce!");
        int op = 0;
        try (Scanner dados = new Scanner(System.in)) {
            while (op != 6) {
                App.menu();
                op = dados.nextInt();
                switch (op) {
                    case 1 -> Cliente.adcionarcliente(dados);
                    case 2 -> Produto.adcionarproduto(dados);
                    case 3 -> Produto.exibirtodos();
                    case 4 -> Cliente.exibirclientes();
                    case 5 -> fazerPedido(dados);
                    case 6 -> System.out.println("Saindo...");
                    default -> System.out.println("Operação invalida. Tente novamente.");
                }
            }
        }
        System.out.println("Obrigado por usar o GreenEcommerce!");
    }
    
    public static void menu(){
                System.out.println("\n - Menu de Operacoes: -\n");
                System.out.println("1 - Cadastrar Cliente");
                System.out.println("2 - Cadastrar Produto");
                System.out.println("3 - Exibir Produtos");
                System.out.println("4 - Exibir Clientes");
                System.out.println("5 - Fazer Pedido");
                System.out.println("6 - Sair\n");
                System.out.println();
                System.out.print("Digite o numero da operacao: ");
    }
    private static void fazerPedido(Scanner dados) {
    System.out.println("\n - Fazer Pedido: -\n");
    Cliente.exibirclientes();
    System.out.print("Insira ID do cliente que fará compras: ");
    int clienteid = dados.nextInt();

    Cliente clienteselecionado = Cliente.getClienteById(clienteid);
    if (clienteselecionado == null) {
        System.out.println("Cliente não encontrado.");
        return;
    }
    Carrinho carrinho = clienteselecionado.getCarrinho();
    int op2 = 0;
    while (op2 != 6) {
        System.out.println("--- Carrinho de Compras ---");
        System.out.println("1 - Adicionar Produto");
        System.out.println("2 - Excluir Produto");
        System.out.println("3 - Visualizar carrinho");
        System.out.println("4 - Esvaziar Carrinho");
        System.out.println("5 - Finalizar Compra");
        System.out.println("6 - Voltar");
        System.out.print("Escolha uma opção: ");

        op2 = dados.nextInt();

        switch (op2) {
            case 1 -> {
                System.out.println("\n - Adicionar Produto - \n");
                carrinho.adicionarAoCarrinho(dados);
            }
            case 2 -> {
                System.out.println("\n - Excluir Produto -\n");
                carrinho.excluirproduto(dados);
            }
            case 3 -> {
                System.out.println("\n - Visualizar carrinho - \n");
                carrinho.exibirItens();
            }
            case 4 -> {
                System.out.println("\n - Esvaziar Carrinho - \n");
                carrinho.esvaziarCarrinho();
            }
            case 5 -> {
                Pedido pedido = new Pedido(clienteselecionado, carrinho);
                pedido.exibirResumoPedido();
                carrinho.finalizarCompra();
            }
            case 6 -> System.out.println("Voltando ao menu principal...");
            default -> System.out.println("Opção inválida.");
        }
    }
}

}
