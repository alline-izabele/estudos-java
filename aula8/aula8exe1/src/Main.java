public class Main {
    public static void main(String[] args) {
        Retangulo ret = new Retangulo();
        Retangulo ret2 = new Retangulo();

        System.out.println(ret.getAltura());
        System.out.println(ret.getBase());

        System.out.println(ret.calcArea());
        System.out.println(ret.calcPerimetro());

        System.out.println("______________________________");
        ret2.setAltura(80);
        ret2.setBase(20);
        System.out.println(ret2.getAltura());
        System.out.println(ret2.getBase());

        System.out.println(ret2.calcArea());
        System.out.println(ret2.calcPerimetro());
    }
}