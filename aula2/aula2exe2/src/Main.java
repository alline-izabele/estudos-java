import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int idade, cont = 0, soma = 0;
        float media;
        Scanner ler = new Scanner(System.in);

        do{
            System.out.println("Informe a idade da criança:");
            idade = ler.nextInt();
            if(idade >0){
                soma += idade;
                cont++;
            }

        }while(idade > 0);
        media = soma/cont;
        System.out.println("A média das idades é de:"+media);
    }
}