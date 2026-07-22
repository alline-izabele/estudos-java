public class VIP extends Ingresso{
    private double valorAdicional = 80;

    public double getValorAdicional(){
        return valorAdicional;
    }
    public void setValorAdicional(double valorAdicional){
        this.valorAdicional = valorAdicional;
    }

    @Override
    public void imprimeValor(){
        double total = this.getValor() + this.valorAdicional;
        System.out.println(total);
    }
}
