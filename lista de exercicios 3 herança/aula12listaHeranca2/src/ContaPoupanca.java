public class ContaPoupanca extends ContaBancaria{
    private int diaRendimento;

    public ContaPoupanca(String cliente, int numConta, double saldo, int diaRendimento){
        super(cliente, numConta, saldo);
        this.diaRendimento = diaRendimento;
    }

    public int getDiaRendimento(){
        return this.diaRendimento;
    }


    public void setDiaRendimento(int diaRendimento){
        this.diaRendimento = diaRendimento;
    }

    public double calNovoSaldo(double saldo, double taxaRend){
        double rendimento = this.getSaldo() * taxaRend;
        this.setSaldo(this.getSaldo() + rendimento);
        return this.getSaldo();
    }
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Dia do rendimento (conta poupança): " + this.getDiaRendimento());
    }

    public double sacar(double taxaRend, double saque){
        double saldoAposSaque = super.sacar(saque);
        this.calNovoSaldo(saldoAposSaque, taxaRend);
        return this.getSaldo();
    }
}
