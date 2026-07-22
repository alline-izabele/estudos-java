public class ContaBancaria {
    private String cliente;
    private int numConta;
    private double saldo;

    public ContaBancaria(String cliente, int numConta, double saldo){
        this.cliente = cliente;
        this.numConta = numConta;
        this.saldo = saldo;
    }

    public String getCliente(){
        return cliente;
    }
    public void setCliente(String cliente){
        this.cliente = cliente;
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public double getSaldo(){
        return saldo;
    }
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }


    public double sacar(double saque){
        if (this.saldo < saque){
            System.out.println("Não é possível sacar!");
        } else {
            this.saldo -= saque;
        }
        return this.saldo;
    }

    public double depositar(double deposito){
        this.saldo += deposito;
        return this.saldo;
    }

    public void mostrar(){
        System.out.println("\nNome do cliente: " + this.getCliente());
        System.out.println("\nNúmero da conta:" + this.getNumConta());
        System.out.println("\nSaldo disponível: " + this.getSaldo());
    }
}
