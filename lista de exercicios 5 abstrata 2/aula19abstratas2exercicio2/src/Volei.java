public class Volei extends JogoComBola implements Jogo{

    public Volei(String equipe1, String equipe2) {
        super(equipe1, equipe2);
    }

    @Override
    public void setNomesEquipes(String equipe1, String equipe2) {

    }

    @Override
    public void iniciar() {
        System.out.println("Jogo de volei iniciado");
    }

    @Override
    public void jogar() {
        System.out.println("Jogando volei");
    }

    @Override
    public void finalizar() {
        System.out.println("Jogo de volei finalizado");
    }
}
