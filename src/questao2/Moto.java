package questao2;

public class Moto extends Veiculo {
    public Moto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public String mover() {
        return "A moto está se movendo sobre duas rodas.";
    }
}


