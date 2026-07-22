import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Clientes c1 = new PessoaFisica("Alline", "Rua Camélias", 199999999, 369369369);
        Clientes c2 = new PessoaJuridica("Gabriela", "Rua Girassol", 1999988999, 369477559);
        Clientes c3 = new PessoaFisica("Amanda", "Rua Ameixas", 1777777799, 1472583629);
        Produtos e1 = new Eletrico("abc123", "Energiaa", 50, "caixa");
        Produtos e2 = new Eletrico("def456", "Caboo", 70, "metro");
        Produtos a1 = new Alvenaria("ghi789", "Madeira", 90, "kg");

        ArrayList<Clientes> clienteList = new ArrayList<>();
        ArrayList<Produtos> prods = new ArrayList<>();

        clienteList.add(c1);
        clienteList.add(c2);
        clienteList.add(c3);

        prods.add(e1);
        prods.add(e2);
        prods.add(a1);

        System.out.println("Clientes com a letra A:");

        for(Clientes c:clienteList){
            if(c.getNome().startsWith("A")){
                System.out.println(c.getNome()+ " - "+ c.getEnd()+" - "+ c.getTel());
            }
        }

        System.out.println("Os produtos eletricos estão com desconto, confira-os:");
        for(Produtos p:prods){
            if(p instanceof Eletrico){
                System.out.println("Nome: " + p.getCod());
                System.out.println("Valor normal: " + p.getPreco());
                System.out.println("Unidade: " + p.getUnidade());
                System.out.println("Valor com desconto: " + ((Eletrico) p).calcDesconto());
            }
            if(p instanceof Alvenaria){
                if(p.getPreco() < 100){
                    System.out.println("Produtos de alvenaria com valor inferior a 100: ");
                    System.out.println("Nome: " + p.getCod());
                    System.out.println("Valor normal: " + p.getPreco());
                    System.out.println("Unidade: " + p.getUnidade());
                }

            }
        }
    }
}