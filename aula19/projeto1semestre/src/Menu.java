import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    int opc1, opc2, qtd;
    int mVelho = 0, mJovem = 99999, qtd60 = 0, qtdM18 = 0;
    double mediaIdadeClientes = 0;
    Cliente[] clientes;

    Scanner ler = new Scanner(System.in);
    ArrayList<Cliente> clientesLista = new ArrayList<Cliente>();

    public void menu(){
        do {
            System.out.println("=======================");
            System.out.println("Digite a opção desejada:\n");
            System.out.println("1 - Cadastrar \n");
            System.out.println("2 - Buscar \n");
            System.out.println("3 - Excluir \n");
            System.out.println("4 - Estatisticas \n");
            System.out.println("5 - Sair");
            System.out.println("-----------------------");

            opc1 = ler.nextInt();
            ler.nextLine();
            if (opc1 == 1) {
                System.out.println("Digite a categoria:");
                System.out.println("1 - Cliente");
                System.out.println("2 - Produto");

                opc2 = ler.nextInt();
                if (opc2 == 1) {
                    System.out.println("Quantidade de clientes a serem cadastrados:\n");
                    qtd = ler.nextInt();
                    ler.nextLine();

                    clientes = new Cliente[qtd];

                    for (int i = 0; i < qtd; i++) {
                        clientes[i] = new Cliente();
                        System.out.println("Insira na ordem: \nnome, CPF, sexo (F/M), idade e quantidade de itens comprados.\n");
                        clientes[i].setNome(ler.nextLine());
                        clientes[i].setCpf(ler.nextLine());
                        clientes[i].setFouM(ler.nextLine().charAt(0));
                        clientes[i].setIdade(Integer.parseInt(ler.nextLine()));
                        clientes[i].setQtdItensComprados(Integer.parseInt(ler.nextLine()));
                        clientes[i].exibir();

                        clientesLista.add(clientes[i]);
                    }
                }
                System.out.println("=======================");
            } else if (opc1 == 2) {

                System.out.println("Digite o começo do nome do cliente a ser buscado");
                String busca = ler.nextLine().trim().toLowerCase();
                for (Cliente c : clientesLista) {

                    if (c.getNome().toLowerCase().startsWith(busca)) {
                        System.out.println("Cliente encontrado. Informações:");
                        c.exibir();
                    }
                    else{
                        System.out.println("Cliente não encontrado.");
                    }
                }
            } else if (opc1 == 3) {
                System.out.println("Digite o nome do cliente a ser excluido");
                String deletado = ler.nextLine().trim();


                boolean remover = clientesLista.removeIf(c ->{
                    if (c.getNome().equalsIgnoreCase(deletado)) {
                        System.out.println("Cliente encontrado. Deletando do sistema...");
                        c.exibir();
                        return true;
                    }
                    else{
                        System.out.println("Cliente não encontrado");
                    }
                    return false;
                });

            } else if (opc1 == 4) {
                for (Cliente c : clientesLista) {
                    if (c.getIdade() < mJovem) {
                        mJovem = c.getIdade();
                    }
                    if (c.getIdade() > mVelho) {
                        mVelho = c.getIdade();
                    }

                    if (c.getIdade() > 60) {
                        qtd60++;
                    } else if (c.getIdade() < 18) {
                        qtdM18++;
                    }

                    mediaIdadeClientes += c.getIdade();
                }
                mediaIdadeClientes /= clientesLista.size();

                System.out.println("O cliente mais jovem possui " + mJovem + " anos");
                System.out.println("O cliente mais velho possui " + mVelho + " anos");
                System.out.println("A quantidade de clientes com mais de 60 anos é de: " + qtd60);
                System.out.println("A quantiade de clientes com menos de 18 anos é de: " + qtdM18);
                System.out.println("A média de idade dos clientes cadastrados é de: " + mediaIdadeClientes);
            }
        }while(opc1 != 5);
    }

}
