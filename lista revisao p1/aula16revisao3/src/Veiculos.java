public class Veiculos {
    private String modelo;
    private double preco;

    public Veiculos(String modelo, double preco) {
        this.modelo = modelo;
        this.preco = preco;
    }

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double obterReajuste(){
        return 1;
    }

    public void printDadosPreReajuste(){
        System.out.println("Veiculo: " + getClass() + "\nModelo: " + getModelo() + "\nPreço: " + getPreco()+ "\n");
    }

    public void printDadosPosReajuste(){
        System.out.println("Veiculo: " + getClass() + "\nModelo: " + getModelo() + "\nPreço: " + obterReajuste()+ "\n");
    }
}
