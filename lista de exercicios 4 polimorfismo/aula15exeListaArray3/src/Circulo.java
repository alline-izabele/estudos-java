public class Circulo extends FormaBidimensional{
    private double raio;

    public Circulo(String nome, double raio){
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
        return (raio*getPi());
    }

    @Override
    public void exibirDados(){
        System.out.println("Raio: "+getRaio());
    }

}
