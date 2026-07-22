import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Novo novo1 = new Novo("Rua Carmelias", 160.000, 30.000);
        Novo novo2 = new Novo("Rua Rosas", 230.000, 70.000);
        Novo novo3 = new Novo("Rua Lirios", 315.000, 20.000);
        Antigo antigo1 = new Antigo("Rua Ametistas", 160.000, 30.000);
        Antigo antigo2 = new Antigo("Rua Quartzos", 230.000, 70.000);
        Antigo antigo3 = new Antigo("Rua Rubis", 315.000, 20.000);

        ArrayList<Imovel> imoveis = new ArrayList<Imovel>();
        imoveis.add(novo1);
        imoveis.add(novo2);
        imoveis.add(novo3);
        imoveis.add(antigo1);
        imoveis.add(antigo2);
        imoveis.add(antigo3);

        System.out.println("Todos os imóveis disponíveis: \n");
        for(Imovel i:imoveis){
            i.mostrar();
        }
        System.out.println("Um cliente quer comprar um imóvel novo. Recupere os imóveis da lista e imprima" +
                " somente os dados dos imóveis novos para ele.");

        for(Imovel i:imoveis){
            if(i instanceof Novo){
                i.mostrar();
            }
        }
    }
}