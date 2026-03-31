package exercicio5;

class Bateria extends Instrumento {

    public Bateria(String marca) {
        super(marca, "Percussão");
    }

    @Override
    public void tocar() {
        System.out.println("Tocando bateria");
    }
}