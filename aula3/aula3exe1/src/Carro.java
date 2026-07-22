public class Carro {
    String cor;
    String marca;
    int quilometragem;
    double preco;
    String placa;

    public void ligar(){
        System.out.println("Ligando carro");
    }
    public double aumento(){
        return preco*1.15;
    }
    public void pintar(String novaCor){
        cor = novaCor;
    }
}
