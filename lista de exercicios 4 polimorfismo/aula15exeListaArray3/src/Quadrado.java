public class Quadrado extends FormaBidimensional{
    private double largura;

    public Quadrado(String nome, double largura) {
        super(nome);
        this.largura = largura;
    }
    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    @Override
    public double obterArea(){
        return (largura*largura);
    }

    @Override
    public void exibirDados(){
        System.out.println("Largura (quadrado): "+getLargura());
    }
}
