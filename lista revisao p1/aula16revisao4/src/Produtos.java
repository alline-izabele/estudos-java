public class Produtos {
    private String cod;
    private String desc;
    private double preco;
    private String unidade;

    public Produtos(String cod, String desc, double preco, String unidade) {
        this.cod = cod;
        this.desc = desc;
        this.preco = preco;
        this.unidade = unidade;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }
}
