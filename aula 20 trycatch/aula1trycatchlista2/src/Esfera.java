public class Esfera extends FormaTridimensional{
    private double raio;

    public Esfera(String nome, double raio){
        super(nome);
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }
    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    public double obterArea(){
        return (4*getPi()*(raio*raio));
    }

    @Override
    public double obterVolume(){
        return ((4/3)*getPi()*(raio*raio*raio));
    }

    @Override
    public void exibirDados(){
        System.out.println("Raio: "+getRaio());
    }
}
