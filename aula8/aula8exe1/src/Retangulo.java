public class Retangulo {
    private double base;
    private double altura;

    public Retangulo(){
        this.altura = 1;
        this.base = 1;
    }

    public Retangulo(double base, double altura){
        this.altura = altura;
        this.base = base;
    }

    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        if(base >= 1 && base <= 20){
            this.base = base;
        }else {
            System.out.println("Valor inválido");
        }
    }

    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        if(altura >= 1 && altura <= 20){
            this.altura = altura;
        }
        else {
            System.out.println("Valor inválido");
        }
    }

    public double calcPerimetro(){
        return 2*(altura+base);
    }

    public double calcArea(){
        return altura*base;
    }
}



