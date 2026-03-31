package exercicio5;

class Violao extends Instrumento {

    public Violao(String marca) {
        super(marca, "Corda");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando violão");
    }
}