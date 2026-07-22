public class Main {
    public static void main(String[] args) {
        ContaBancaria normal = new ContaBancaria("Ana", 12345, 300);
        ContaPoupanca poup = new ContaPoupanca("Beatriz", 45678, 800, 15);
        ContaEspecial esp = new ContaEspecial("Camila", 78912, 1200, 200);


        System.out.println("Informações iniciais da conta 1: ----------------------------------------------------------");
        normal.mostrar();
        System.out.println("\nNovo saldo após depósito: ");
        System.out.println(normal.depositar(700));

        System.out.println();
        System.out.println("\nNovo saldo após o saque: ");
        System.out.println(normal.sacar(100));

        System.out.println("Informações finais da conta 1: ----------------------------------------------------------");
        normal.mostrar();


        System.out.println("-----------------------------------------------------");
        System.out.println("-----------------------------------------------------");


        System.out.println("Informações iniciais da conta 2 (poupança): ----------------------------------------------------------");

        poup.mostrar();
        System.out.println("\nNovo saldo após depósito: ");
        System.out.println(poup.depositar(500));

        System.out.println();
        System.out.println("\nNovo saldo após o saque e aplicação da taxa de rendimento: ");
        System.out.println(poup.sacar(0.05, 50));

        System.out.println("Informações finais da conta 2: ----------------------------------------------------------");
        poup.mostrar();


        System.out.println("-----------------------------------------------------");
        System.out.println("-----------------------------------------------------");


        System.out.println("Informações iniciais da conta 3 (especial): ----------------------------------------------------------");

        esp.mostrar();
        System.out.println("\nNovo saldo após depósito: ");
        System.out.println(esp.depositar(200));

        System.out.println();
        System.out.println("\nNovo saldo após o saque:");
        System.out.println(esp.sacar(1500));

        System.out.println("Informações finais da conta 2: ----------------------------------------------------------");
        esp.mostrar();

    }
}