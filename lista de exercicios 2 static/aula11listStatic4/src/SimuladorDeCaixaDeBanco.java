public class SimuladorDeCaixaDeBanco {

    private static int numeroDoCliente = 0;
    private int numeroDoCaixa;

    SimuladorDeCaixaDeBanco(int n)
    {
        numeroDoCaixa = n;
        numeroDoCliente++;
        System.out.println("Caixa "+numeroDoCaixa+" iniciou operação.");
        proximoAtendimento();

    }

    public static int getNumeroDoCliente() {
        return numeroDoCliente;
    }

    public static void setNumeroDoCliente(int numeroDoCliente) {
        SimuladorDeCaixaDeBanco.numeroDoCliente = numeroDoCliente;
    }

    public int getNumeroDoCaixa() {
        return numeroDoCaixa;
    }

    public void setNumeroDoCaixa(int numeroDoCaixa) {
        this.numeroDoCaixa = numeroDoCaixa;
    }

    public void proximoAtendimento()
    {
        System.out.print("Cliente com a senha no "+numeroDoCliente+" , favor ");
        System.out.println("dirigir-s ao caixa no "+numeroDoCaixa+".");
    }
}