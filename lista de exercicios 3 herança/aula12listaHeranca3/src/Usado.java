public class Usado extends Imovel{
    private double desconto;

    public Usado(String cod, String end, double preco, double desconto){
        super(cod, end, preco);
        this.desconto = desconto;
    }

    public double getDesconto(){
        return desconto;
    }
    public void setDesconto(double desconto){
        this.desconto = desconto;
    }

    @Override
    public double valorFinal(){
        this.setPreco(this.getPreco() - desconto);
        return this.getPreco();
    }
}
