public class Eletrico extends Produtos{

    private double descontoPreco;

    public Eletrico(String cod, String desc, double preco, String unidade) {
        super(cod, desc, preco, unidade);
    }

    public double calcDesconto(){
        descontoPreco = getPreco()-(getPreco()*0.2);
        return descontoPreco;
    }
}
