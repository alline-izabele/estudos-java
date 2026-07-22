public class Bolsista extends Aluno{
    private double bolsa;

    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Bolsa: "+ bolsa);
    }

    public Bolsista(String nome, int idade, int ra, double bolsa) {
        super(nome, idade, ra);
        this.bolsa = bolsa;
    }

    public double getBolsa() {
        return bolsa;
    }

    public void setBolsa(double bolsa) {
        this.bolsa = bolsa;
    }
}
