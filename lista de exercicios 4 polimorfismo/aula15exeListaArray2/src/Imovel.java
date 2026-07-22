public class Imovel {
    private String end;
    private double preco;

    public Imovel(String end, double preco){
        this.end = end;
        this.preco = preco;
    }

    public String getEnd(){
        return end;
    }
    public void setEnd(String end){
        this.end = end;
    }

    public double getPreco(){
        return preco;
    }
    public void setPreco(double preco){
        this.preco = preco;
    }

    public void mostrar(){
        System.out.println("Endereço: "+ getEnd());
        System.out.println("Preço: "+ getPreco());
        System.out.println();
    }
}
