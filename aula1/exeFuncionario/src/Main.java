import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nome;
        String cargo;
        int idade;
        double salario;
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite o nome do funcionário:");
        nome = scan.nextLine();

        System.out.println("Digite o cargo do funcionário:");
        cargo = scan.nextLine();

        System.out.println("Digite a idade do funcionário:");
        idade = scan.nextInt();

        System.out.println("Digite o salário do funcionário:");
        salario = scan.nextDouble();

        System.out.println(""+nome+", "+cargo+", "+idade+" anos e recebe R$"+salario);
    }
}