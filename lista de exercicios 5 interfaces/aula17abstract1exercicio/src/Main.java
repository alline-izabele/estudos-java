import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Empregado e1 = new Assalariado("Jose", "Silva", "12345678920", 3500);
        Empregado e2 = new Assalariado("Ana", "Beatriz", "98765432120", 3700);
        Empregado e3 = new Horista("Gabriel", "Moreira", "75395125830", 30, 30);
        Empregado e4 = new Horista("Julia", "Andrade", "75395411580", 15, 40);
        Empregado e5 = new Comissionado("André", "Fritz", "7986542583", 50, 10);
        Empregado e6 = new Comissionado("Wanda", "Carla", "12457355063", 40, 20);

        int totalVendas = 0;
        double valorTotalVendas = 0.0;

        ArrayList<Empregado> lista = new ArrayList<Empregado>();

        lista.add(e1);
        lista.add(e2);
        lista.add(e3);
        lista.add(e4);
        lista.add(e5);
        lista.add(e6);

        for(Empregado e:lista){
            if(e instanceof Comissionado){
                totalVendas += ((Comissionado) e).getTotalVenda();
                valorTotalVendas = (((Comissionado) e).getTotalVenda())* ((Comissionado) e).getTaxaComissao();
            }
        }
        System.out.println("Valor total de vendas da empresa: ");
        System.out.println(valorTotalVendas);
        System.out.println("Quantidade de vendas:");
        System.out.println(totalVendas);
    }
}