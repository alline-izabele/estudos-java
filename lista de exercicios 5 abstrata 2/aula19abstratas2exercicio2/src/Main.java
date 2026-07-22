import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        int jogoBola = 0;
        int jogoCarta = 0;

        JogoComBola j1 = new Volei("Campinas", "Piracicaba");
        JogoComBola j2 = new Futebol("Santos", "Paysandu");
        JogoDeCartas c1 = new Truco();
        JogoDeCartas c2 = new Buraco();

        ArrayList<Jogo> jogos = new ArrayList<Jogo>();
        jogos.add(j1);
        jogos.add(j2);
        jogos.add(c1);
        jogos.add(c2);

        for(Jogo j:jogos){
            j.iniciar();
            j.jogar();
            if(j instanceof JogoComBola){
                jogoBola++;
            }
            else if(j instanceof JogoDeCartas){
                jogoCarta++;
            }
        }
        System.out.println("Quantidade de jogos com bola: " +jogoBola);
        System.out.println("Quantidade de jogos com cartas: " +jogoCarta);
    }
}