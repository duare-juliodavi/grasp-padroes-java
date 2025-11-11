package model;

import java.util.ArrayList;
import java.util.List;

/*
 * GRASP: CREATOR
 * A classe Pedido é responsável por criar seus próprios ItemPedido,
 * pois ela contém e gerencia os itens (forte relação de composição).
 * Assim, o princípio Creator é aplicado corretamente.
 */
public class Pedido {
    private List<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(Produto produto, int quantidade) {
        ItemPedido item = new ItemPedido(produto, quantidade);
        itens.add(item);
    }

    public double calcularTotal() {
        return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    public void listarItens() {
        itens.forEach(System.out::println);
        System.out.println("Total: R$" + calcularTotal());
    }
}
