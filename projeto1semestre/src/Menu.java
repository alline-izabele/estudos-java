import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    int opc1, opc2;

    /*Funcionario f1 = new Funcionario("barbara", 17, 'F',"programadora", "445.689.288-93",5000.00);
    Funcionario f2 = new Funcionario("lucas",16, 'M',"fisica","445.689.288-93",7000.00);*/

    Scanner ler = new Scanner(System.in);
    ArrayList<Cliente> clientesLista = new ArrayList<Cliente>();
    ArrayList<Funcionario> func = new ArrayList<Funcionario>();
    ArrayList<Produtos> listaProdutos = new ArrayList<Produtos>();

    public void menu(){

        /*func.add(f1);
        func.add(f2);*/

        do {
            System.out.println("=======================");
            System.out.println("Digite a opção desejada:\n");
            System.out.println("1 - Cadastrar \n");
            System.out.println("2 - Buscar \n");
            System.out.println("3 - Excluir \n");
            System.out.println("4 - Relatórios \n");
            System.out.println("5 - Listagem de produtos \n");
            System.out.println("6 - Sair");
            System.out.println("-----------------------");

            opc1 = ler.nextInt();
            ler.nextLine();
            if (opc1 == 1) {
                System.out.println("Digite a categoria:");
                System.out.println("1 - Cliente");
                System.out.println("2 - Funcionario");
                System.out.println("3 - Produto");

                opc2 = ler.nextInt();
                ler.nextLine();
                if (opc2 == 1) {
                    cadastrarCliente();
                }
                else if(opc2 == 2){
                    cadastrarFuncionario();
                }
                else if(opc2 == 3){
                    cadastrarProdutos();
                }
            }
                //System.out.println("=======================");
            else if (opc1 == 2) {

                System.out.println("Digite a categoria:");
                System.out.println("1 - Cliente");
                System.out.println("2 - Funcionario");
                System.out.println("3 - Produto");

                opc2 = ler.nextInt();
                ler.nextLine();
                if (opc2 == 1) {
                    buscarCliente();
                }
                else if(opc2 == 2){
                    buscarFuncionario();
                }
                else if(opc2 == 3){
                    buscarProdutos();
                }

            } else if (opc1 == 3) {
                System.out.println("Digite a categoria:");
                System.out.println("1 - Cliente");
                System.out.println("2 - Funcionario");
                System.out.println("3 - Produto");

                opc2 = ler.nextInt();
                ler.nextLine();
                if (opc2 == 1) {
                    excluirCliente();
                }
                else if(opc2 == 2){
                    excluirFuncionario();
                }
                else if(opc2 == 3){
                    excluirProdutos();
                }

            } else if (opc1 == 4) {

                System.out.println("Digite a categoria:");
                System.out.println("1 - Estatisticas dos clientes");
                System.out.println("2 - Relatório de preços dos produtos");

                opc2 = ler.nextInt();
                ler.nextLine();
                if (opc2 == 1) {
                    estatisticasClientes();
                }
                else if(opc2 == 2){
                    relatorioPrecos();
                }

            }
            else if(opc1 == 5){
                listarProdutos();
            }

        }
        while(opc1 != 6);
    }

    public void cadastrarCliente(){
        int qtd;
        Cliente[] clientes;
        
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

    public void buscarCliente(){
        System.out.println("Digite o começo do nome do cliente a ser buscado");
        String busca = ler.nextLine().trim().toLowerCase();
        for (Cliente c : clientesLista) {

            if (c.getNome().toLowerCase().startsWith(busca)) {
                System.out.println();
                System.out.println("Cliente encontrado. Informações:");
                c.exibir();
            }
            else{
                System.out.println("Cliente não encontrado.");
            }
        }
    }

    public void excluirCliente(){
        System.out.println("Digite o nome do cliente a ser excluido");
        String deletado = ler.nextLine().trim();


        boolean remover = clientesLista.removeIf(c ->{
            if (c.getNome().equalsIgnoreCase(deletado)) {
                System.out.println();
                System.out.println("Cliente encontrado. Deletando do sistema...");
                c.exibir();
                return true;
            }
            else{
                System.out.println("Cliente não encontrado");
            }
            return false;
        });

    }

    public void estatisticasClientes(){
        int mVelho = 0, mJovem = 99999, qtd60 = 0, qtdM18 = 0;
        double mediaIdadeClientes = 0;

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

    public void cadastrarFuncionario(){

        System.out.println("Cadastrando funcionário: ");
        System.out.println("-------------------------");


        System.out.println("Nome: ");
        String nome = ler.nextLine();

        System.out.println("Idade");
        int idade = ler.nextInt();
        ler.nextLine();

        System.out.println("F ou M: ");
        char foum = ler.nextLine().charAt(0);


        System.out.println("setor: ");
        String setor = ler.nextLine();

        System.out.println("salario: ");
        double salario = ler.nextDouble();

        ler.nextLine();

        System.out.println("cpf: ");
        String cpf = ler.nextLine();

        Funcionario newF = new Funcionario(nome, idade, foum, setor, cpf, salario);

        func.add(newF);
        System.out.println("Funcionário cadastrado com sucesso!");

    }

    public void buscarFuncionario(){
        System.out.println("Buscando funcionário: ");
        System.out.println("Digite o nome do funcionário: ");

        String busca = ler.nextLine().trim().toLowerCase();

        for (Funcionario f : func) {
            if (f.getNome().toLowerCase().startsWith(busca)) {
                f.exibir();
            }
        }
    }

    public void excluirFuncionario() {
        System.out.println("Excluindo funcionários: ");
        System.out.println("digite o nome do funcionário a ser excluído: ");
        String nome = ler.nextLine();
        func.removeIf(f -> f.getNome().equalsIgnoreCase(nome));
        System.out.println("Funcionário(s) removido(s) com nome: " +nome);
        System.out.println("--------------------------------");
    }

    public void cadastrarProdutos(){
        System.out.print("Descrição: ");
        String descricao = ler.nextLine();

        System.out.print("Preço: ");
        double preco = ler.nextDouble();
        ler.nextLine();

        System.out.print("Material: ");
        String material = ler.nextLine();

        System.out.print("Nome do produto: ");
        String nomeProduto = ler.nextLine();

        System.out.print("Código do produto: ");
        double codigo = ler.nextDouble();
        ler.nextLine();

        Produtos novo = new Produtos(descricao, preco, material, nomeProduto, codigo);
        listaProdutos.add(novo);
        System.out.println("\nProduto adicionado com sucesso!");
    }

    public void listarProdutos(){
        if (listaProdutos.isEmpty()) {
            System.out.println("\nNenhum produto cadastrado.");

        } else {
            System.out.println("\n--- Lista de Produtos ---");
            for (Produtos p : listaProdutos) {
                System.out.println(p);
            }
        }
    }

    public void buscarProdutos(){
        System.out.println("\n--- Buscar Produto ---");
        System.out.println("1. Por descrição");
        System.out.println("2. Por código");
        System.out.println("3. Por preço");
        System.out.print("Escolha: ");
        int opcaoBusca = ler.nextInt();
        ler.nextLine();

        switch (opcaoBusca) {

            case 1:
                System.out.print("Digite parte da descrição: ");
                String descBusca = ler.nextLine().toLowerCase();
                for (Produtos p : listaProdutos) {
                    if (p.getDescricao().toLowerCase().contains(descBusca)) {
                        System.out.println(p);
                    }
                }
                break;

            case 2:
                System.out.print("Digite o código: ");
                double codBusca = ler.nextDouble();
                for (Produtos p : listaProdutos) {
                    if (p.getCodigo().equals(codBusca)) {
                        System.out.println(p);
                    }
                }
                break;

            case 3:
                System.out.print("Digite o preço: ");
                double precoBusca = ler.nextDouble();
                for (Produtos p : listaProdutos) {
                    if (p.getPreco().equals(precoBusca)) {
                        System.out.println(p);
                    }
                }
                break;

            default:
                System.out.println("Opção inválida.");
        }
    }

    public void excluirProdutos(){
        System.out.print("\nInforme o código do produto a excluir: ");
        double codigoExcluir = ler.nextDouble();
        boolean removido = false;

        for (Produtos p : listaProdutos) {
            if(p.getCodigo() == codigoExcluir)
            {
                listaProdutos.remove(p);
                System.out.println("\nProduto removido com sucesso.");
                removido = true;
                break;
            }
        }

        if (!removido) {
            System.out.println("\nProduto não encontrado.");
        }
    }

    public void relatorioPrecos(){
        if (listaProdutos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            double maisCaro = listaProdutos.get(0).getPreco() ;
            double maisBarato = listaProdutos.get(0).getPreco();
            Produtos prodMaisCaro = listaProdutos.get(0);
            Produtos prodMaisBarato = listaProdutos.get(0);
            double soma = 0;

            for (Produtos p : listaProdutos) {
                double precoAtual = p.getPreco();
                soma = soma +  precoAtual;

                if (precoAtual > maisCaro) {
                    maisCaro = precoAtual;
                    prodMaisCaro = p;
                }

                if (precoAtual < maisBarato) {
                    maisBarato = precoAtual;
                    prodMaisBarato = p;
                }
            }

            double media = soma / listaProdutos.size();
            int acimaMedia = 0;

            for (Produtos p : listaProdutos) {
                if (p.getPreco() > media) {
                    acimaMedia++;
                }
            }

            System.out.println("\n--- Relatório de Preços ---");
            System.out.println("Produto mais caro:   "  + prodMaisCaro);
            System.out.println("Produto mais barato:  " + prodMaisBarato);
            System.out.printf("Média de preços: %.2f%n" , media);
            System.out.println("Quantidade acima da média:  " + acimaMedia);
        }
    }
}
