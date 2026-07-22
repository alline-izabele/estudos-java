public class Main {
    public static void main(String[] args) {
        Comida c1 = new Comida(12345, "Coxinha", 7.00, 39000);

        System.out.println(c1.getDescricao());
        c1.setDescricao("Salgado de presunto e queijo");
        System.out.println(c1.getCodigo());
        System.out.println(c1.getDescricao());
        System.out.println(c1.getPreco());
        System.out.println(c1.getValorEnergetico());

        System.out.println("--------------------------");

        Comida c2 = new Comida(56789);

        System.out.println(c2.getCodigo());
        System.out.println(c2.getDescricao());
        System.out.println(c2.getPreco());
        System.out.println(c2.getValorEnergetico());

        System.out.println("--------------------------");

        Comida c3 = new Comida(96385, "Pizza");

        System.out.println(c3.getCodigo());
        System.out.println(c3.getDescricao());
        System.out.println(c3.getPreco());
        System.out.println(c3.getValorEnergetico());
    }
}