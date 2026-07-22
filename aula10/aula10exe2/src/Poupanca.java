public class Poupanca {
    private static double taxaJurosAnual;
    private double saldo;

    public Poupanca(double saldo) {
        this.saldo = saldo;
        taxaJurosAnual = 0.3;
    }

    public static double getTaxaJurosAnual() {
        return taxaJurosAnual;
    }

    public static void setTaxaJurosAnual(double taxaJurosAnual) {
        Poupanca.taxaJurosAnual = taxaJurosAnual;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double calcularJurosMensais(){
        double jurosMensais;
        jurosMensais = (saldo*taxaJurosAnual)/12;
        return jurosMensais;
    }

    public static void modificaTaxaJuros(){
        taxaJurosAnual = 0.4;
    }
}
