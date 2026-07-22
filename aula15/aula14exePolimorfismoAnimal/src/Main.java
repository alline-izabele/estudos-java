import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Animal a1 = new Animal("animal1");
        Cachorro c1 = new Cachorro("Lulu", "sem raça");
        Gato g1 = new Gato("Peido", true);

        ArrayList<Animal> lista = new ArrayList<Animal>();
        lista.add(a1);
        lista.add(c1);
        lista.add(g1);
        //lista.add("AAA"); nao vai funcionar pela parametrizacao

        for(Animal a:lista){ //lista = arraylist, onde para cada iteracao (for) cada elemento da lista é jogado em a objeto do tipo (Animal) pai
            a.mostrar();
            //casting:
            if(a instanceof Cachorro){
                Cachorro c = (Cachorro) a;
                c.morder();
            }
            else if(a instanceof Gato){
                Gato g = (Gato) a;
                g.miar();
            }
        }
    }
}