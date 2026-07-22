public class Assalariado extends Funcionario{
    private double salario;

    public Assalariado(String name, double salario) {
        super(name);
        this.salario = salario;
    }

    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public double recebePagamento(){
        return this.salario;
    }
}
