public class Main {
    public static void main(String[] args) {
        double total = 0;

        Item i1 = new Item(123456, "Camiseta", 2, 40.0);
        total = i1.getTotal();

        System.out.println("Total da primeira compra:");
        System.out.println(i1.getTotal());

        Item i2 = new Item();

        i2.setCodigo(456789);
        i2.setDescricao("Calça jeans");
        i2.setPrecoItem(80.0);
        i2.setQtdComprada(3);

        System.out.println("Total da segunda compra:");
        System.out.println(i2.getTotal());

    }
}