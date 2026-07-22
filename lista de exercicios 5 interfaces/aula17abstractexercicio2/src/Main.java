import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        TipoPagamento c1 = new CartaoCredito(200, 21);
        TipoPagamento c2 = new CartaoCredito(490, 10);
        TipoPagamento d1 = new Dinheiro(150, 0);
        TipoPagamento d2 = new Dinheiro(621, 0);
        TipoPagamento ch1 = new Cheque(340, 9);
        TipoPagamento ch2 = new Cheque(570, 1);

        ArrayList<TipoPagamento> lista = new ArrayList<TipoPagamento>();

        lista.add(c1);
        lista.add(c2);
        lista.add(d1);
        lista.add(d2);
        lista.add(ch1);
        lista.add(ch2);

        for(TipoPagamento t:lista){
            System.out.println("Pagamento:\nTipo:");
            System.out.println(t.getClass());
            System.out.println("Verificação:\n");
            t.verificarValidade();
        }
    }
}