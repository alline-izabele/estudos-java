public class Moto extends Veiculos{
    private int ano;
    double reajuste = 0.0;

    public Moto(String modelo, double preco, int ano) {
        super(modelo, preco);
        this.ano = ano;
    }

    public int getAno() {
        return ano;
    }
    public void setAno(int ano) {
        this.ano = ano;
    }

    @Override
    public double obterReajuste(){

        if(ano > 2008){
            reajuste = getPreco()+(getPreco()*0.1);
        }
        else{
            reajuste = getPreco();
        }
        return reajuste;
    }
}
