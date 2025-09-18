package questao2;

public class Carro extends Veiculo {
    public Carro(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public String mover() {
        return "O carro está se movendo sobre quatro rodas.";
    }
}


