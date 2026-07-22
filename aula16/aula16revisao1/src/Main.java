import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Livro l1 = new Livro(1, "Titanic", 30, "Alguem");
        Cd c1 = new Cd(2, "Beatles", 50, 12);

        ArrayList<Produto> lista = new ArrayList<>();
        lista.add(l1);
        lista.add(c1);

        for(Produto p:lista){
            p.toString();
        }
    }
}