public class Futebol extends JogoComBola implements Jogo{

    public Futebol(String equipe1, String equipe2) {
        super(equipe1, equipe2);
    }

    @Override
    public void setNomesEquipes(String equipe1, String equipe2) {

    }

    @Override
    public void iniciar() {
        System.out.println("Jogo de futebol iniciado");
    }

    @Override
    public void jogar() {
        System.out.println("Jogando futebol");
    }

    @Override
    public void finalizar() {
        System.out.println("Jogo de futebol finalizado");
    }
}
