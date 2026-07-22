import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Tetraedro extends FormaTridimensional{
    private double lado;

    public Tetraedro(String nome, double lado){
        super(nome);
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    public double obterArea(){
        return(sqrt(3)*(pow(lado,2)));
    }

    public double obterVolume(){
        return (((lado*lado*lado)*(sqrt(2)))/12);
    }
}
