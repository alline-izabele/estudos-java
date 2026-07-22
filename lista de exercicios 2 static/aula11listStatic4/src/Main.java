public class Main {
    public static void main(String[] args) {
        int j = 10;
        for (int i= 0; i <10; i++){
            SimuladorDeCaixaDeBanco banco1 = new SimuladorDeCaixaDeBanco(j);
            System.out.println("A quantidade de clientes atendidos é de: " + SimuladorDeCaixaDeBanco.getNumeroDoCliente());
            System.out.println("\n");
            j--;
        }

    }
}