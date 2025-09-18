package questao9;

public class Assalariado extends Funcionario {
    private double salarioMensal;

    public Assalariado(String nome, String cargo, double salarioMensal) {
        super(nome, cargo);
        this.salarioMensal = salarioMensal;
    }

    public double getSalarioMensal() {
        return salarioMensal;
    }

    public void setSalarioMensal(double salarioMensal) {
        this.salarioMensal = salarioMensal;
    }

    @Override
    public double calcularSalario() {
        return salarioMensal;
    }
}
