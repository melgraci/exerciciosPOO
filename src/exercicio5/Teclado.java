package exercicio5;

class Teclado extends Instrumento {

    public Teclado(String marca) {
        super(marca, "Eletrônico");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando teclado");
    }
}