package controller;

import model.Pedido;
import model.Produto;

/*
 * GRASP: CONTROLLER
 * A classe PedidoController atua como intermediária entre a interface (usuário)
 * e a lógica de negócio (modelo). Ela recebe solicitações externas e coordena
 * as ações apropriadas nas classes de domínio, mantendo baixo acoplamento.
 */
public class PedidoController {
    private Pedido pedido;

    public PedidoController() {
        this.pedido = new Pedido();
    }

    public void adicionarProduto(String nome, double preco, int quantidade) {
        Produto produto = new Produto(nome, preco);
        pedido.adicionarItem(produto, quantidade);
    }

    public void mostrarResumoPedido() {
        pedido.listarItens();
    }
}
