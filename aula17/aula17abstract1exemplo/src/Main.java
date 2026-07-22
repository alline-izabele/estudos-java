public class Main {
    public static void main(String[] args) {
        //Pessoa p1 = new Pessoa("Ana"); não funciona pois é abstrato
        Medico m1 = new Medico("Jose");
        //Pessoa pa1 = new Paciente(); paciente é abstrato
        Pessoa r1 = new Renal("Roberto");

        m1.consultar();
        ((Renal) r1).sofrer();
        r1.consultar();

        Pessoa p = new Medico("Alberto");
    }
}