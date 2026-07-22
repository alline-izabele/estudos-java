import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        int contM = 0;
        int contC = 0;
        double baratoM = 999999;
        double baratoC = 999999;

        Veiculos v1 = new Moto("Steet", 50000, 2020);
        Veiculos v2 = new Moto("Scooter", 10000, 2008);
        Veiculos v3 = new Moto("Bagger", 35000, 2024);
        Veiculos v4 = new Carro("Sedan", 200000, 2025);
        Veiculos v5 = new Carro("SUV", 80000, 2021);
        Veiculos v6 = new Carro("Elétrico", 97000, 2024);

        Veiculos vBM = new Moto(" ", 0, 0);
        Veiculos vBC = new Carro(" ", 0, 0);

        ArrayList<Veiculos> veiculosLista = new ArrayList<>();

        veiculosLista.add(v1);
        veiculosLista.add(v2);
        veiculosLista.add(v3);
        veiculosLista.add(v4);
        veiculosLista.add(v5);
        veiculosLista.add(v6);

        System.out.println("Veiculos antes do reajuste:\n");
        for(Veiculos v:veiculosLista){
            v.printDadosPreReajuste();
        }

        System.out.println("Veiculos depois do reajuste:\n");
        for(Veiculos o:veiculosLista){
            o.printDadosPosReajuste();

            if(o instanceof Moto){
                contM++;
                if(o.getPreco() < baratoM){
                    baratoM = o.getPreco();
                    vBM = o;
                }
            }
            else{
                contC++;
                if(o.getPreco() < baratoC){
                    baratoC = o.getPreco();
                    vBC = o;
                }
            }
        }

        System.out.println("Quantidade de motos: " +contM);
        System.out.println("Quantidade de carros: " +contC);


        System.out.println("Informações da moto mais barata: \nNome: "+ vBM.getModelo()+ "\nPreço: "+vBM.getPreco()+"\nAno: " + ((Moto) vBM).getAno());
        System.out.println("Informações do carro mais barato: \nNome: "+ vBC.getModelo() +"\nPreço: "+vBC.getPreco() + "\nAno: " + ((Carro)vBC).getKm());

    }
}