public class Novo extends Imovel{
    private double precoAdc;

    public Novo(String cod, String end, double preco, double precoAdc){
        super(cod, end, preco);
        this.precoAdc = precoAdc;
    }
    public double getPrecoAdc(){
        return precoAdc;
    }
    public void setPrecoAdc(double precoAdc){
        this.precoAdc = precoAdc;
    }

    @Override
    public double valorFinal(){
        return this.getPreco() + this.getPrecoAdc();
    }
}
