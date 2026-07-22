public class Carro {

    //atributos
    String placa;
    String cor;
    String marca;
    String modelo;
    int km;
    double preco;

    //metodos
    public void ligar(){
        System.out.println("Ligando carro");
    }

    public double aumentarPreco(){
        return preco*1.15;
    }

    public void pintar(String novaCor){
        cor = novaCor;
    }
}
