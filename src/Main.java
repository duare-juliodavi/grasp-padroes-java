import controller.PedidoController;

public class Main {
    public static void main(String[] args) {
        PedidoController controller = new PedidoController();

        controller.adicionarProduto("Mouse Gamer", 150.0, 2);
        controller.adicionarProduto("Teclado Mecânico", 350.0, 1);
        controller.adicionarProduto("Headset", 200.0, 1);

        controller.mostrarResumoPedido();
    }
}
