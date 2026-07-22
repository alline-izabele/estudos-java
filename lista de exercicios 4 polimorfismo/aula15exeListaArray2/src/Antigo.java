public class Antigo extends Imovel{
    private double descontoPreco;

    public Antigo(String end, double preco, double descontoPreco){
        super(end, preco);
        this.descontoPreco = descontoPreco;
    }

    @Override
    public double getPreco(){
        return (super.getPreco() - descontoPreco);
    }
    public double getDescontoPreco(){
        return descontoPreco;
    }
    public void setDescontoPreco(double descontoPreco){
        this.descontoPreco = descontoPreco;
    }
}
