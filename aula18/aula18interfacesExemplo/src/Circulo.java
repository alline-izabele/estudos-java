public class Circulo extends Forma implements AreaCalculavel, Calculator{

    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI*(raio*raio);
    }

    @Override
    public void mostrarDados() {
        System.out.println("Raio: " + raio);
        System.out.println("Área: " + calcularArea());
    }

    @Override
    public double calcularPerimetro() {
        setPerimetro(2*Math.PI*raio);
        return getPerimetro();
    }

    @Override
    public double diametro() {
        return raio*2;
    }
}
