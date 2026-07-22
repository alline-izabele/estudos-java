import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        VIP v1 = new VIP();
        VIP v2 = new VIP();
        VIP v3 = new VIP();
        Comum c1 = new Comum();
        Comum c2 = new Comum();
        Comum c3 = new Comum();
        double faturamento = 0;

        ArrayList<Ingresso> vendidos = new ArrayList<Ingresso>();
        vendidos.add(v1);
        vendidos.add(v2);
        vendidos.add(v3);
        vendidos.add(c1);
        vendidos.add(c2);
        vendidos.add(c3);

        for(Ingresso i:vendidos){
            faturamento += i.getValor();
        }
        System.out.println("Faturamento total = " + faturamento3);
    }
}