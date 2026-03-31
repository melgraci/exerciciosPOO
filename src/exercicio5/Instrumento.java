package exercicio5;

abstract class Instrumento {
    String marca;
    String tipo;

    public Instrumento(String marca, String tipo) {
        this.marca = marca;
        this.tipo = tipo;
    }

    public abstract void tocar();
}