public abstract class Forma {
    private double perimetro;
    private double area;

    public Forma() {
        this.perimetro = 0;
        this.area = 0;
    }

    public double getPerimetro() {
        return perimetro;
    }
    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    public double getArea() {
        return area;
    }
    public void setArea(double area) {
        this.area = area;
    }

    //classes abstratas nao sao instanciadas, porem os gets e sets sao utilizados nas classes filhas para o super

    public abstract double calcularPerimetro();
}
