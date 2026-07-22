public class Estoque {
    private String nome;
    private int qtdAtual;
    private int qtdMinima;

    public Estoque(){
        this.nome = "";
        this.qtdAtual = 0;
        this.qtdMinima = 0;
    }
    public Estoque(String nome, int qtdAtual, int qtdMinima){
        this.nome = nome;
        this.qtdAtual = qtdAtual;
        this.qtdMinima = qtdMinima;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQtdAtual() {
        return qtdAtual;
    }

    public void setQtdAtual(int qtdAtual) {
        this.qtdAtual = qtdAtual;
    }

    public int getQtdMinima() {
        return qtdMinima;
    }

    public void setQtdMinima(int qtdMinima) {
        this.qtdMinima = qtdMinima;
    }

    public void reporEstoque(int qtd){
        this.qtdAtual += qtd;
    }

    public void darBaixa(int qtd){
        this.qtdAtual -= qtd;
    }

    public String mostra(){
        String dados;
        dados = ("Produto: "+this.nome+"\nQuantidade atual: "+qtdAtual+"\nQuantidade minima: "+qtdMinima);
        return dados;
    }

    public boolean precisaRepor(){
        if(this.qtdAtual <= this.qtdMinima){
            return true;
        }
        else{
            return false;
        }

    }
}
