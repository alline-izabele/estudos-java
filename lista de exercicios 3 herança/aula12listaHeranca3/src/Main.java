public class Main {
    public static void main(String[] args) {
        Imovel casa1 = new Imovel("a123", "Rua Caramelo", 300.000);
        Usado casa2 = new Usado("b456", "Rua Esmeralda", 500.000, 50.000);
        Novo casa3 = new Novo("c789", "Rua Jasmine", 400.000, 40.000);

        System.out.println();

        System.out.println("Imovel 1:" + casa1.getCod() + " \nEndereço: " + casa1.getEnd() + "\nPreço: " + casa1.getPreco() + "\n");
        System.out.println("Imovel 2 (usado):" + casa2.getCod() + " \nEndereço: " + casa2.getEnd() + "\nPreço: " + casa2.getPreco() + "\nDesconto: " + casa2.getDesconto() + "\n");
        System.out.println("Imovel 3 (novo):" + casa3.getCod() + " \nEndereço: " + casa3.getEnd() + "\nPreço: " + casa3.getPreco() + "\nPreço adicional: " + casa3.getPrecoAdc() + "\n");
    
        System.out.println("\nPreço final do imóvel 1: " + casa1.valorFinal());
        System.out.println("\nPreço final do imóvel 2 (usado): " + casa2.valorFinal());
        System.out.println("\nPreço final do imóvel 3 (novo): " + casa3.valorFinal());
    }
}