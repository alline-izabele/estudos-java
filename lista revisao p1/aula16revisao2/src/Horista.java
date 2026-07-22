public class Horista extends Funcionario{
    private double valorHora;
    private double horasTrabalhadas;

    public Horista(String name, double valorHora, double horasTrabalhadas) {
        super(name);
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getValorHora() {
        return valorHora;
    }
    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }
    public void setHorasTrabalhadas(double horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double recebePagamento(){
        return getValorHora()*getHorasTrabalhadas();
    }

    public void adicionarHoras(double horasTrabalhadas){
        setHorasTrabalhadas(getHorasTrabalhadas() + horasTrabalhadas);
    }

}
