public class Main {
    public static void main(String[] args) {
        Quadrado q1 = new Quadrado(4);
        Circulo c1 = new Circulo(2);

        q1.mostrarDados();
        System.out.println("---------");
        c1.mostrarDados();

        System.out.println("=================");

        AreaCalculavel a2 = new Quadrado(6);
        a2.mostrarDados();
        System.out.println("---------");
        AreaCalculavel a3 = new Circulo(4);
        a3.mostrarDados();

        System.out.println("=================");
        Esfera e1 = new Esfera(2);
        e1.mostrarDados();

    }
}