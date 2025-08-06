package org.example;

import java.time.LocalDateTime;

public class Pedido {

    private final Cliente cliente;
    private final double total;
    private final LocalDateTime dataHora;

    public Pedido(Cliente cliente, Carrinho carrinho) {
        this.cliente = cliente;
        this.total = carrinho.calcularTotal();
        this.dataHora = LocalDateTime.now();
    }

    public void exibirResumoPedido() {
        System.out.println("\n=== Resumo do Pedido ===");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Data: " + dataHora);
        System.out.printf("Total: R$ %.2f\n", total);
    }
}
