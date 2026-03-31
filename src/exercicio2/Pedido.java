package exercicio2;

import java.util.ArrayList;

public class Pedido {
    private int numero;
    private String data;
    private ArrayList<ItemPedido> itens;

    public Pedido(int numero, String data) {
        this.numero = numero;
        this.data = data;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    
    public double calcularTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }

    public void mostrarPedido() {
        System.out.println("Pedido numero: " + numero + " Data: " + data);
        
        for (ItemPedido item : itens) {
            item.mostrarItem();
        }

        System.out.println("Total do pedido: " + calcularTotal());
    }
}