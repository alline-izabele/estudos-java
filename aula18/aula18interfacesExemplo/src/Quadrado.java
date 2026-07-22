public class Quadrado extends Forma implements AreaCalculavel{

    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado*lado;
    }

    @Override
    public void mostrarDados() {
        System.out.println("Lado: " + lado);
        System.out.println("Área: " + calcularArea());
    }

    @Override
    public double calcularPerimetro() {
        setPerimetro(lado*4);
        return getPerimetro();
    }
}
