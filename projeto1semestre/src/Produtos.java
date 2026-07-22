public class Produtos {

    private String Descricao ;
    private Double preco ;
    private String nomeProduto;
    private Double codigo ;
    private String material;



    public Produtos(String descricao, Double preco, String material, String nomeProduto, Double codigo) {
        Descricao = descricao;
        this.preco = preco;
        this.material = material;
        this.nomeProduto = nomeProduto;
        this.codigo = codigo;
    }


    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getDescricao() {
        return Descricao;
    }

    public void setDescricao(String descricao) {
        Descricao = descricao;
    }

    public Double getCodigo() {
        return codigo;
    }

    public void setCodigo(Double codigo) {
        this.codigo = codigo;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String toString()
    {
        return "Descrição: " + Descricao + ", Preço: " + preco + ", nome do produto: " + nomeProduto + ", Codigo: " + codigo + ", Material: " + material;
    }
}
