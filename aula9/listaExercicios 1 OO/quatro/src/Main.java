public class Main {
    public static void main(String[] args) {
        Estoque e1 = new Estoque("Impressora", 13, 6);
        Estoque e2 = new Estoque("Monitor", 11, 13);
        Estoque e3 = new Estoque("Mouse", 6, 2);

        e1.darBaixa(5);
        System.out.println("Baixa realizada!");
        e2.reporEstoque(7);
        System.out.println("Reposição realizada!");
        e3.darBaixa(4);
        System.out.println("Baixa realizada!");

        System.out.println("Precisa repor a/o "+e1.getNome()+"?\n"+e1.precisaRepor());
        System.out.println("Precisa repor a/o "+e2.getNome()+"?\n"+e2.precisaRepor());
        System.out.println("Precisa repor a/o "+e3.getNome()+"?\n"+e3.precisaRepor());

        System.out.println("-------------------------------------------------------");

        System.out.println(e1.mostra());
        System.out.println(e2.mostra());
        System.out.println(e3.mostra());
    }
}