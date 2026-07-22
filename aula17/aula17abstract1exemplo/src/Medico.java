public class Medico extends Pessoa{

    public Medico(String nome) {
        super(nome);
    }

    @Override
    public void consultar() {
        System.out.println("Médico consultando");
    }
}
