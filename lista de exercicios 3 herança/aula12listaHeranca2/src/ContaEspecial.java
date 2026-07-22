public class ContaEspecial extends ContaBancaria{
    private double limite;

    public ContaEspecial(String cliente, int numConta, double saldo, double limite){
        super(cliente,numConta, saldo);
        this.limite = limite;
    }
    public void setLimite(double limite){
        this.limite = limite;
    }
    public double getLimite(){
        return this.limite;
    }

    @Override
    public double sacar(double saque) {
        double saldoDisponivel = this.getSaldo() + this.limite;
        if (saque > saldoDisponivel) {
            System.out.println("Não é possível sacar!");
        } else {
            this.setSaldo(this.getSaldo() - saque);
        }
        return this.getSaldo();
    }
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Limite (conta especial): " + this.getLimite());
    }
}
