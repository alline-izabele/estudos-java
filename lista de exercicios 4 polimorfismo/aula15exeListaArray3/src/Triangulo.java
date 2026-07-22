public class Triangulo extends FormaBidimensional{
    private double base;
    private double altura;

    public Triangulo(String nome, double base){
        super(nome);
        this.base = base;
    }

    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public double obterArea(){
        return ((base*altura)/2);
    }

    @Override
    public void exibirDados(){
        System.out.println("Base: "+getBase());
        System.out.println("Altura: "+getAltura());
    }
}
