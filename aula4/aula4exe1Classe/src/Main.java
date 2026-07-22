public class Main {
    public static void main(String[] args) {

        //criando instancia - o objeto c1
        Carro c1 = new Carro();
        c1.cor = "Azul";
        c1.km = 0;
        c1.marca = "Chevrolet";
        c1.modelo = "Onix";
        c1.placa = "ABC123";
        c1.preco = 50000;
        System.out.println(c1.placa);
        System.out.println(c1.preco);
        c1.ligar();
        double aumento = c1.aumentarPreco();
        System.out.println("Novo preço: "+ aumento);

        System.out.println("===================");
        Carro c2 = new Carro();
        c2.cor = "Prata";
        c2.km = 150000;
        c2.marca = "Fiat";
        c2.modelo = "Marea Turbo";
        c2.placa = "XYZ789";
        c2.preco = 36500;
        System.out.println(c2.cor);
        System.out.println(c2.marca);
        c2.pintar("Vermelho");
        System.out.println(c2.cor);
    }
}