public class Cubo extends FormaTridimensional{
    private double largura;

    public Cubo(String nome, double largura){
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
        return (6*(largura*largura));
    }

    @Override
    public double obterVolume(){
        return (largura*largura*largura);
    }

    @Override
    public void exibirDados(){
        System.out.println("Largura (cubo): "+getLargura());
    }
}
