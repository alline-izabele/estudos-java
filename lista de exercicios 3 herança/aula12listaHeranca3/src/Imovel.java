public class Imovel {
    private String cod;
    private String end;
    private double preco;

    public Imovel(String cod, String end, double preco){
        this.cod = cod;
        this.end = end;
        this.preco = preco;
    }

    public String getCod(){
        return cod;
    }
    public void setCod(String cod){
        this.cod = cod;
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

    public double valorFinal(){
        return preco;
    }
}
