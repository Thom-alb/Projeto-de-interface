package org.example;

import java.util.Scanner;

public class App {

/* fala sor tudo bem, quberei a cabeça para fazer esse trabaçho e não sei se vai rodar bem, foi bem legal aprender herança, acabei ficando sem computador 
 * e ai usei o bloco de notas para continuar escrevendo kskskskksks, rezo a deus para funcionar bem, muito obrigado pelo seu apoio, atençao e dedicação 
 * em aula sor :).
 */
    public static void main(String[] args) {
 
        new Produto("Notebook", 2500.00, 15);
        new Produto("Celular", 1500.00, 10);
        new Produto("Fone", 320, 50);
        new Servico("Manutenção", 100.0, 2);
        new Servico("Instalação", 80.0, 1.5);

        System.out.println("Bem-vindo ao GreenEcommerce!");

        int op = 0;
        try (Scanner dados = new Scanner(System.in)) {
            while (op != 7) {
                menu();
                op = dados.nextInt();

                switch (op) {
                    case 1 -> Cliente.adicionarCliente(dados);
                    case 2 -> Produto.adicionarProduto(dados);
                    case 3 -> Servico.adicionarServico(dados);
                    case 4 -> exibirItens();
                    case 5 -> Cliente.exibirclientes();
                    case 6 -> fazerPedido(dados);
                    case 7 -> System.out.println("Saindo...");
                    default -> System.out.println("Operação inválida. Tente novamente.");
                }
            }
        }

        System.out.println("Obrigado por usar o GreenEcommerce!");
    }

    public static void menu() {
        System.out.println("\n=== Menu de Operações ===");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar Produto");
        System.out.println("3 - Cadastrar Serviço");
        System.out.println("4 - Exibir Itens");
        System.out.println("5 - Exibir Clientes");
        System.out.println("6 - Fazer Pedido");
        System.out.println("7 - Sair");
        System.out.print("Escolha a opção: ");
    }

    public static void exibirItens() {
        System.out.println("\n--- Produtos Cadastrados ---");
        Produto.exibirtodos();

        System.out.println("\n--- Serviços Cadastrados ---");
        Servico.exibirTodos();
    }

    public static void fazerPedido(Scanner dados) {
        System.out.println("\n=== Fazer Pedido ===");
        Cliente.exibirclientes();
        System.out.print("Insira o ID do cliente que fará compras: ");
        int clienteId = dados.nextInt();

        Cliente clienteSelecionado = Cliente.getClienteById(clienteId);
        if (clienteSelecionado == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        Carrinho carrinho = clienteSelecionado.getCarrinho();
        int op2 = 0;

        while (op2 != 6) {
            System.out.println("\n--- Carrinho de Compras ---");
            System.out.println("1 - Adicionar Item");
            System.out.println("2 - Remover Item");
            System.out.println("3 - Visualizar Carrinho");
            System.out.println("4 - Esvaziar Carrinho");
            System.out.println("5 - Finalizar Compra");
            System.out.println("6 - Voltar");
            System.out.print("Escolha uma opção: ");
            op2 = dados.nextInt();

            switch (op2) {
                case 1 -> carrinho.adicionarAoCarrinho(dados);
                case 2 -> carrinho.excluirproduto(dados);
                case 3 -> carrinho.exibirItens();
                case 4 -> carrinho.esvaziarCarrinho();
                case 5 -> {
                    Pedido pedido = new Pedido(clienteSelecionado, carrinho);
                    pedido.exibirResumoPedido();
                    carrinho.finalizarCompra();
                }
                case 6 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}
