public class Novo extends Imovel{
    private double adicionalPreco;

    public Novo(String end, double preco, double adicionalPreco){
        super(end, preco);
        this.adicionalPreco = adicionalPreco;
    }

    @Override
    public double getPreco(){
        return (adicionalPreco + super.getPreco());
    }
    public double getAdicionalPreco(){
        return adicionalPreco;
    }
    public void setAdicionalPreco(double adicionalPreco){
        this.adicionalPreco = adicionalPreco;
    }

}
