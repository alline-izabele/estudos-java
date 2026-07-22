public class Item {
    private int codigo;
    private String descricao;
    private int qtdComprada;
    private double precoItem;

    public Item(){
        this.codigo = 0;
        this.descricao = "";
        this.qtdComprada = 0;
        this.precoItem = 0;
    }

    public Item(int codigo, String descricao, int qtdComprada, double precoItem){
        this.codigo = codigo;
        this.descricao = descricao;
        this.qtdComprada = qtdComprada;
        this.precoItem = precoItem;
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

    public int getQtdComprada() {
        return qtdComprada;
    }

    public void setQtdComprada(int qtdComprada) {
        if(qtdComprada < 0){
            this.qtdComprada = 0;
        }
        else{
            this.qtdComprada = qtdComprada;
        }
    }

    public double getPrecoItem() {
        return precoItem;
    }

    public void setPrecoItem(double precoItem) {
        if(precoItem < 0){
            this.precoItem = 0;
        }
        else{
            this.precoItem = precoItem;
        }
    }

    public double getTotal(){
        return qtdComprada*precoItem;
    }
}
