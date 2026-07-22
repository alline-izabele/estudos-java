public class Caderno {
    String marca;
    int paginas;
    String cor;
    double preco;
    double peso;
    Boolean pautada;

    public void rasgado(){
        System.out.println("O caderno está com páginas rasgadas.");
    }
    public void todoUsado(){
        System.out.println("O caderno está totalmente utilizado");
    }
    public void trocar(){
        System.out.println("Caderno sem pauta.");
        if(!pautada){
            pautada = true;
            System.out.println("Caderno trocado por um com pauta");
        }
    }
}
