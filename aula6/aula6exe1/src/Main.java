public class Main {
    public static void main(String[] args) {

        //criando instancia - o objeto c1
        Carro c1 = new Carro();
        //c1.cor = "Azul";

        c1.setCor("Azul");
        c1.setKM(0);
        c1.setMarca("Chevrolet");
        c1.setModelo("Onix");
        c1.setPlaca("ABC123");
        c1.setPreco(50000);

        System.out.println(c1.getPlaca());
        System.out.println(c1.getPreco());
        c1.ligar();
        double aumento = c1.aumentarPreco();
        System.out.println("Novo preço: "+ aumento);

        System.out.println("===================");
        Carro c2 = new Carro();

        c2.setCor("Prata");
        c2.setKM(150000);
        c2.setMarca("Fiat");
        c2.setModelo("Marea Turbo");
        c2.setPlaca("XYZ789");
        c2.setPreco(36500);

        System.out.println(c2.getCor());
        System.out.println(c2.getMarca());
        c2.pintar("Vermelho");
        System.out.println(c2.getCor());
    }
}