package exercicio2;


public class Main {
    public static void main(String[] args) {
       Pedido pedido = new Pedido(1, "31/03/2026");

        ItemPedido item1 = new ItemPedido("Notebook", 1, 3500.0);
        ItemPedido item2 = new ItemPedido("Mouse", 2, 50.0);

        pedido.adicionarItem(item1);
        pedido.adicionarItem(item2);

        pedido.mostrarPedido();
    }
}
