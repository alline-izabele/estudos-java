public class Renal extends Paciente{

    public Renal(String nome) {
        super(nome);
    }

    @Override
    public void sofrer() {
        System.out.println("Renal sofrendo");
    }

    @Override
    public void consultar() {
        System.out.println("Paciente consultando");
    }
}
