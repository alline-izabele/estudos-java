public class Truco extends JogoDeCartas implements Jogo{

    @Override
    public int qtdCartasDistribuidas() {
        return 18;
    }

    @Override
    public int numeroParticipantes() {
        return 6;
    }

    @Override
    public void iniciar() {
        System.out.println("Truco iniciando");
    }

    @Override
    public void jogar() {
        System.out.println("Jogando truco");
    }

    @Override
    public void finalizar() {
        System.out.println("Truco finalizado");
    }
}
