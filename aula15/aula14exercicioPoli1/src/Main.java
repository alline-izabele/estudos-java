import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Animal a1 = new Animal("Animal", 0);
        Animal c1 = new Cachorro("Rex", 5);
        Animal cav1 = new Cavalo("Philip", 18);
        Animal p1 = new Preguica("Soninho", 31);

        ArrayList<Animal> lista = new ArrayList<>();
        lista.add(a1);
        lista.add(c1);
        lista.add(cav1);
        lista.add(p1);

        for(Animal a:lista){
            a.mostrar();
            a.emitirSom();

            if(a instanceof Cachorro){
                Cachorro c = (Cachorro) a;
                c.corre();
            }
            else if(a instanceof Cavalo){
                Cavalo cav = (Cavalo) a;
                cav.corre();
            }
            else if(a instanceof Preguica){
                Preguica p = (Preguica) a;
                p.sobeArvore();
            }
        }

    }
}