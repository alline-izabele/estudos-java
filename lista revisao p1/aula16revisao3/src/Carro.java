public class Carro extends Veiculos{
    private double km;
    double reajuste = 0.0;

    public Carro(String modelo, double preco, double km) {
        super(modelo, preco);
        this.km = km;
    }

    public double getKm() {
        return km;
    }
    public void setKm(double km) {
        this.km = km;
    }

    @Override
    public double obterReajuste() {

        if(km > 100000){
            reajuste = getPreco()-(getPreco()*0.8);
        }
        else{
            reajuste = getPreco();
        }
        return reajuste;
    }
}
