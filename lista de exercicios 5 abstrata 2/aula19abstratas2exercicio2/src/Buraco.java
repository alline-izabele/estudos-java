public class Buraco extends JogoDeCartas implements Jogo{


    @Override
    public int qtdCartasDistribuidas() {
        return 6;
    }

    @Override
    public int numeroParticipantes() {
        return 3;
    }

    @Override
    public void iniciar() {
        System.out.println("Buraco iniciando");
    }

    @Override
    public void jogar() {
        System.out.println("Jogando buraco");
    }

    @Override
    public void finalizar() {
        System.out.println("Buraco finalizado");
    }
}
