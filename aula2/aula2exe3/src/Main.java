import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        double produto, lucro, precoVenda;
        Scanner ler = new Scanner(System.in);
        int i = 0;
        while(i<20){
            System.out.println("Informe o valor do produto:");
            produto = ler.nextDouble();
            if(produto < 100){
                lucro = 20;
            }
            else{
                lucro = 50;
            }
            precoVenda = lucro + produto;

            System.out.println("O preço de venda do produto é de R$"+precoVenda);
            i++;
        }
    }
}