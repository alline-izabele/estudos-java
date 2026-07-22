public class Comida {
    private int codigo;
    private String descricao;
    private double preco;
    private double valorEnergetico;

    public Comida(int codigo, String descricao, double preco, double valorEnergetico){
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.valorEnergetico = valorEnergetico;
    }

    public Comida(int codigo, String descricao){
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = 0;
        this.valorEnergetico = 0.0;
    }

    public Comida(int codigo){
        this.codigo = codigo;
        this.descricao = "";
        this.preco = 0;
        this.valorEnergetico = 0.0;
    }

    public Comida(String descricao){
        this.codigo = 0;
        this.descricao = descricao;
        this.preco = 0;
        this.valorEnergetico = 0.0;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getValorEnergetico() {
        return valorEnergetico;
    }

    public void setValorEnergetico(double valorEnergetico) {
        this.valorEnergetico = valorEnergetico;
    }
}
