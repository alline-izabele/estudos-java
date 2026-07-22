public class VIP extends Ingresso{
    private double valorAdicional = 80;

    @Override
    public double getValor(){
        return (super.getValor() + valorAdicional);
    }

    @Override
    public void imprimeValor(){
        System.out.println(this.getValor());
    }
}
