import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        double salarioFixo, totalVendas, valorTotal;
        double comissao = 0.15;
        String nome;
        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o nome do vendedor:");
        nome = ler.nextLine();

        System.out.println("Informe o salário do vendedor:");
        salarioFixo = ler.nextDouble();

        System.out.println("Informe o total de vendas do vendedor:");
        totalVendas = ler.nextDouble();

        valorTotal = comissao * totalVendas;
        valorTotal += salarioFixo;

        //System.out.println("O nome do vendedor é "+nome+", com o salário de R$ "+salarioFixo+"." +
                //"\nEle vendeu um total de R$"+totalVendas+", recebendo R$ "+(comissao*totalVendas)+" ficando com o salário de R$ "+valorTotal);

        System.out.printf("O nome do vendedor é %s, com o salário de R$ %.2f.\n Ele vendeu um total de R$ %.2f, recebendo R$ %.2f ficando com o salário de R$ %.2f", nome, salarioFixo, totalVendas, (comissao*totalVendas), valorTotal);

    }
}